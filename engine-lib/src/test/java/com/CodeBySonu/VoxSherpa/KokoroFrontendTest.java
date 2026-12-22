package com.CodeBySonu.VoxSherpa;

import static org.junit.Assert.assertEquals;

import com.k2fsa.sherpa.onnx.OfflineTtsConfig;
import com.k2fsa.sherpa.onnx.OfflineTtsKokoroModelConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

/**
 * The Chinese frontend comes from a consumer-supplied tts_frontend.zip. sherpa-onnx rejects a config that names a
 * lexicon or rule FST that is not on disk, which would fail every Kokoro load, so only present files may be named.
 */
public class KokoroFrontendTest {
    private static final String[] LEXICONS = {"lexicon-us-en.txt", "lexicon-zh.txt"};
    private static final String[] FSTS = {"phone-zh.fst", "date-zh.fst", "number-zh.fst"};

    @Rule public TemporaryFolder tmp = new TemporaryFolder();

    private final OfflineTtsKokoroModelConfig kokoro = new OfflineTtsKokoroModelConfig();
    private final OfflineTtsConfig config = new OfflineTtsConfig();

    private String dirWith(String... names) throws IOException {
        File dir = tmp.newFolder();
        for (String name : names) {
            try (FileOutputStream out = new FileOutputStream(new File(dir, name))) {
                out.write('x');
            }
        }
        return dir.getAbsolutePath();
    }

    private static String paths(String dir, String... names) {
        StringBuilder b = new StringBuilder();
        for (String name : names) {
            b.append(b.length() == 0 ? "" : ",").append(new File(dir, name).getAbsolutePath());
        }
        return b.toString();
    }

    @Test
    public void noAssetNamesNoFiles() throws IOException {
        KokoroEngine.applyFrontend(kokoro, config, dirWith(), "");
        assertEquals("", kokoro.getLexicon());
        assertEquals("", config.getRuleFsts());
    }

    @Test
    public void aMissingLexiconNamesNoLexicon() throws IOException {
        KokoroEngine.applyFrontend(kokoro, config, dirWith(LEXICONS[0]), "");
        assertEquals("", kokoro.getLexicon());
    }

    @Test
    public void aMissingFstNamesNoRules() throws IOException {
        KokoroEngine.applyFrontend(kokoro, config, dirWith(FSTS[0], FSTS[1]), "");
        assertEquals("", config.getRuleFsts());
    }

    @Test
    public void theFullAssetIsWiredIn() throws IOException {
        String dir = dirWith("lexicon-us-en.txt", "lexicon-zh.txt", "phone-zh.fst", "date-zh.fst", "number-zh.fst");
        KokoroEngine.applyFrontend(kokoro, config, dir, "");
        assertEquals(paths(dir, LEXICONS), kokoro.getLexicon());
        assertEquals(paths(dir, FSTS), config.getRuleFsts());
    }

    @Test
    public void aLexiconOverrideWins() throws IOException {
        KokoroEngine.applyFrontend(kokoro, config, dirWith(LEXICONS), "/sdcard/mine.txt");
        assertEquals("/sdcard/mine.txt", kokoro.getLexicon());
        assertEquals("", config.getRuleFsts());
    }
}
