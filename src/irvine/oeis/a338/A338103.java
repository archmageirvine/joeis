package irvine.oeis.a338;

import java.util.function.IntPredicate;

import irvine.math.z.Z;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A338103 Positive integers not congruent to 0 or 2 modulo 8 which cannot be written as x^2 + y^2 + z^2 + w^2 with x + 2*y + 3*z a positive power of 4, where x, y, z, w are nonnegative integers.
 * @author Gregory Morse
 */
public class A338103 extends RestrictedFourSquareSequence {

  private final IntPredicate mAllowed;
  private int mN = 0;

  protected A338103(final int b, final int c, final IntPredicate allowed) {
    super(1, 0, (x, y, z, w) -> positivePowerOfFour(x + b * y + c * z));
    mAllowed = allowed;
  }

  /** Construct the sequence. */
  public A338103() {
    this(2, 3, n -> n % 8 != 0 && n % 8 != 2);
  }

  private static boolean positivePowerOfFour(final long v) {
    return v > 1 && Long.bitCount(v) == 1 && (Long.numberOfTrailingZeros(v) & 1) == 0;
  }

  @Override
  public Z next() {
    while (true) {
      ++mN;
      if (super.next().isZero() && mAllowed.test(mN)) {
        return Z.valueOf(mN);
      }
    }
  }
}
