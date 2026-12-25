package irvine.oeis.a153;

import irvine.oeis.recur.OverpartitionConvolutionSequence;

/**
 * A153182 Number of overpartitions of n with even M2-rank minus the number of overpartitions of n with odd M2-rank.
 * @author Gregory Morse
 */
public class A153182 extends OverpartitionConvolutionSequence {

  /** Construct the sequence. */
  public A153182() {
    super(0, 1, A153182::weight);
  }

  private static long weight(final int n) {
    if (n == 0) {
      return 1;
    }
    long sum = 0;
    for (int k = 1; k <= n / (k + 2); ++k) {
      final int d = n - k * (k + 2);
      if (d % (2 * k) == 0) {
        final int i = d / (2 * k);
        sum += ((i + k) & 1) == 0 ? 8L * (i + 1) : -8L * (i + 1);
      }
    }
    return sum;
  }
}
