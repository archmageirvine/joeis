package irvine.oeis.a292;

import irvine.oeis.recur.OverpartitionConvolutionSequence;

/**
 * A292511 Expansion of a q-series used by Ramanujan in his Lost Notebook.
 * @author Gregory Morse
 */
public class A292511 extends OverpartitionConvolutionSequence {

  /** Construct the sequence. */
  public A292511() {
    super(0, 1, A292511::weight);
  }

  private static long weight(final int n) {
    long sum = 0;
    for (int k = 1; (long) k * k - 1 <= n; ++k) {
      final int shift = n - (int) ((long) k * k - 1);
      if (shift % (2 * k - 1) == 0) {
        final int m = shift / (2 * k - 1);
        sum += ((k + m) & 1) == 1 ? 2L * m + 1 : -2L * m - 1;
      }
    }
    return sum;
  }
}
