package irvine.oeis.a352;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A352335 Numbers whose representation in the Fibonacci base is a cubefree word.
 * @author Georg Fischer, Gregory Morse
 */
public class A352335 extends FiniteSequence {

  private static void search(final TreeSet<Z> values, final String word, final long value, final long shifted) {
    final int n = word.length();
    for (int k = 1; 3 * k <= n; ++k) {
      if (word.regionMatches(n - 3 * k, word, n - 2 * k, 2 * k)) {
        return;
      }
    }
    values.add(Z.valueOf(value));
    // Appending 0 shifts all Fibonacci weights up one place.
    search(values, word + "0", shifted, shifted + value);
    if (word.endsWith("0")) {
      search(values, word + "1", shifted + 1, shifted + value + 2);
    }
  }

  /** Construct the sequence. */
  public A352335() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> values = new TreeSet<>();
    search(values, "1", 1, 2);
    add(Z.ZERO);
    values.forEach(this::add);
  }
}
