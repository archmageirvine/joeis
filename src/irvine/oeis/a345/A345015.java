package irvine.oeis.a345;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.English;

/**
 * A345015 Starting with 1, the next entry is the next higher odd integer whose spelling in English comes lexicographically earlier.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A345015 extends FiniteSequence {

  /** Construct the sequence. */
  public A345015() {
    super(1, FINITE, new int[0]);
    final String[] words = new String[1000];
    words[0] = "";
    for (int k = 1; k < words.length; ++k) {
      words[k] = English.SINGLETON.toText(k).replace(" and ", " ").trim();
    }
    // The short-scale sequence ends in the billions (Branicky).
    search(words, 3, 0, "", "z");
  }

  private static final String[] SCALES = {"", " thousand ", " million ", " billion "};

  private String search(final String[] words, final int level, final long value, final String prefix, String best) {
    for (int i = level == 0 ? 1 : 0; i < words.length; i += level == 0 ? 2 : 1) {
      final String name = i == 0 ? prefix : prefix + words[i] + SCALES[level];
      if (name.compareTo(best) < 0) {
        final long n = value * 1000 + i;
        if (level == 0) {
          add(Z.valueOf(n));
          best = name;
        } else {
          // A prefix no earlier than the current record prunes an entire block.
          best = search(words, level - 1, n, name, best);
        }
      }
    }
    return best;
  }
}
