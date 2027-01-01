package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a215.A215022;
import irvine.oeis.base.RepresentationNivenRuns;

/**
 * A331085 Positive negaFibonacci-Niven numbers: positive numbers divisible by the number of terms in their negaFibonacci representation (A331083).
 * @author Gregory Morse
 */
public class A331085 extends RepresentationNivenRuns {

  private static final long[] FIB = new long[82];
  static {
    FIB[1] = 1;
    for (int k = 2; k < FIB.length; ++k) {
      FIB[k] = FIB[k - 1] + FIB[k - 2];
    }
  }

  private final boolean mNegative;

  /**
   * Construct the start positions of runs.
   * @param negative use representations of negative integers
   * @param length run length
   */
  protected A331085(final boolean negative, final int length) {
    super(length);
    mNegative = negative;
  }

  /** Construct the sequence. */
  public A331085() {
    this(false, 1);
  }

  @Override
  protected int weight(final long n) {
    // Same bounds as A215022, without constructing the digit string.
    long r = mNegative ? -n : n;
    int count = 0;
    for (int k = FIB.length - 1; k > 0 && r != 0; --k) {
      if ((k & 1) != 0 ? r > FIB[k - 1] : r <= -FIB[k - 1]) {
        r += (k & 1) != 0 ? -FIB[k] : FIB[k];
        ++count;
      }
    }
    return count;
  }

  @Override
  protected int weight(final Z n) {
    return Functions.DIGIT_SUM.i(A215022.encode(mNegative ? n.negate() : n));
  }
}
