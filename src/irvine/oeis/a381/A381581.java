package irvine.oeis.a381;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.base.RepresentationNivenRuns;

/**
 * A381581 Numbers divisible by the sum of the digits in their Chung-Graham representation (A381579).
 * @author Gregory Morse
 */
public class A381581 extends RepresentationNivenRuns {

  private static final long[] BASIS = new long[40];
  private static final byte[] WEIGHT = new byte[1 << 19];
  static {
    BASIS[1] = 1;
    for (int i = 2; i < BASIS.length; ++i) {
      BASIS[i] = 3 * BASIS[i - 1] - BASIS[i - 2];
    }
    int j = 1;
    for (int k = 1; k < WEIGHT.length; ++k) {
      if (k == BASIS[j + 1]) {
        ++j;
      }
      WEIGHT[k] = (byte) (1 + WEIGHT[k - (int) BASIS[j]]);
    }
  }

  /**
   * Construct the start positions of runs.
   * @param length run length
   */
  protected A381581(final int length) {
    super(length);
  }

  /** Construct the sequence. */
  public A381581() {
    this(1);
  }

  @Override
  protected int weight(long n) {
    int count = 0;
    for (int k = BASIS.length - 1; n >= WEIGHT.length; --k) {
      while (n >= BASIS[k]) {
        n -= BASIS[k];
        ++count;
      }
    }
    return count + WEIGHT[(int) n];
  }

  @Override
  protected int weight(final Z n) {
    return Functions.DIGIT_SUM.i(A381579.encode(n));
  }
}
