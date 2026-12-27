package irvine.oeis.a047;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A047701 All positive numbers that are not the sum of 5 nonzero squares.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A047701 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param count number of positive squares
   * @param distinct whether the squares must be distinct
   * @param odd restrict to odd sums
   * @param limit upper bound on the exceptions
   */
  protected A047701(final int count, final boolean distinct, final boolean odd, final int limit) {
    super(1, FINITE, new Z[0]);
    final boolean[][] sums = new boolean[count + 1][limit + 1];
    sums[0][0] = true;
    for (int k = 1; k * k <= limit; ++k) {
      // Descending order prevents reuse of the current square.
      for (int j = 1; j <= count; ++j) {
        final int parts = distinct ? count + 1 - j : j;
        for (int n = k * k; n <= limit; ++n) {
          sums[parts][n] |= sums[parts - 1][n - k * k];
        }
      }
    }
    for (int n = 1; n <= limit; n += odd ? 2 : 1) {
      if (!sums[count][n]) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A047701() {
    this(5, false, false, 33); // Grosswald, Theorem 2.
  }
}
