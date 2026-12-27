package irvine.oeis.a191;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A191234 The number of strong binary words of length n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A191234 extends FiniteSequence {

  private static boolean startsSquare(final String word, final int start) {
    for (int k = 1; start + 2 * k <= word.length(); ++k) {
      if (word.regionMatches(start, word, start + k, k)) {
        return true;
      }
    }
    return false;
  }

  private static void search(final List<Z> counts, final String word) {
    int balance = 0;
    for (int i = 0; i < word.length(); ++i) {
      balance += startsSquare(word, i) ? -1 : 1;
      if (balance < 0) {
        return; // A square persists in every extension.
      }
    }
    if (word.length() > counts.size()) {
      counts.add(Z.ZERO);
    }
    final int pos = word.length() - 1;
    counts.set(pos, counts.get(pos).add(2)); // Include the complement.
    search(counts, word + '0');
    search(counts, word + '1');
  }

  private static List<Z> counts() {
    final List<Z> counts = new ArrayList<>();
    search(counts, "0");
    return counts;
  }

  /** Construct the sequence. */
  public A191234() {
    super(1, FINITE, counts());
  }
}
