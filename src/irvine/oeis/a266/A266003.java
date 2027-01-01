package irvine.oeis.a266;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A266003 Least nonnegative integer y such that n = x^4 - y^3 + z^2 for some nonnegative integers x and z, or -1 if no such y exists.
 * @author Gregory Morse
 */
public class A266003 extends AbstractSequence {

  private static final long SQUARES = squareResidues();
  private final int mPower;
  private final int mOther;
  private final int mStart;
  private final int mSign;
  private int mN;

  protected A266003(final int offset, final int sign, final int start, final int power, final int other) {
    super(offset);
    mN = offset - 1;
    mSign = sign;
    mStart = start;
    mPower = power;
    mOther = other;
  }

  /** Construct the sequence. */
  public A266003() {
    this(0, 1, 0, 3, 4);
  }

  private static long squareResidues() {
    long mask = 0;
    for (int k = 0; k < 64; ++k) {
      mask |= 1L << (k * k & 63);
    }
    return mask;
  }

  private long power(final long y) {
    long p = y;
    for (int k = 1; k < mOther; ++k) {
      p = Math.multiplyExact(p, y);
    }
    return p;
  }

  @Override
  public Z next() {
    final long n = mSign * ++mN;
    // Search in increasing order. Existence for every n is conjectural.
    for (long x = mStart; ; ++x) {
      final long target = Math.addExact(n, Z.valueOf(x).pow(mPower).longValueExact());
      for (long y = mStart; ; ++y) {
        final long power = power(y);
        if (power > target - mStart) {
          break;
        }
        final long r = target - power;
        if ((SQUARES & (1L << (r & 63))) != 0 && Predicates.SQUARE.is(r)) {
          return Z.valueOf(x);
        }
      }
    }
  }
}
