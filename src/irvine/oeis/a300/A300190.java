package irvine.oeis.a300;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A300190 Number of solutions to 1 +- 2 +- 3 +- ... +- n == 0 (mod n).
 * @author Gregory Morse
 */
public class A300190 extends Sequence1 {

  private final boolean mOdd;
  private final boolean mMinusOne;
  private int mN = 0;

  /** Construct the sequence. */
  public A300190() {
    this(false, false);
  }

  /**
   * Count signed sums modulo the number of summands.
   * @param odd use odd summands instead of consecutive integers
   * @param minusOne target -1 with both signs of the initial 1, instead of 0 with a fixed initial 1
   */
  protected A300190(final boolean odd, final boolean minusOne) {
    mOdd = odd;
    mMinusOne = minusOne;
  }

  @Override
  public Z next() {
    final int n = ++mN;
    // Negative signs select a subset whose doubled sum has a prescribed residue.
    // Cancel gcd(2,n); for even n the original sum must have the target parity.
    if ((n & 1) == 0 && !mOdd && ((n & 2) == 0) == mMinusOne) {
      return Z.ZERO;
    }
    final int m = (n & 1) == 0 ? n / 2 : n;
    Z sum = Z.ZERO;
    // At a root of order d dividing m, multiply (1 + x^j) over all summands.
    // Complete cycles give 2 for odd d and 0 for even d. Odd summands alone
    // also give 4 per d terms when d is divisible by 4.
    for (int d = 1; d <= m; ++d) {
      if (m % d == 0 && ((d & 1) != 0 || (mOdd && (d & 3) == 0))) {
        // The residue is zero modulo each contributing d, or coprime to d for target -1.
        final Z weight = mMinusOne ? Functions.MOBIUS.z(d) : Functions.PHI.z(d);
        sum = sum.add(weight.shiftLeft((d & 1) == 0 ? 2 * (n / d) : n / d));
      }
    }
    return sum.divide(mMinusOne ? m : 2L * m);
  }
}
