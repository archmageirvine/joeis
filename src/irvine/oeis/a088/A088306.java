package irvine.oeis.a088;

import java.util.TreeMap;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A088306 Integers n with tan n &gt; |n|, ordered by |n|.
 * @author Gregory Morse
 */
public class A088306 extends Sequence1 {

  private static final CR HALF_PI = CR.PI.divide(2);
  private final TreeMap<Z, Z> mCandidates = new TreeMap<>();
  private Z mLeft = Z.ZERO;
  private Z mLeftDen = Z.ONE;
  private Z mRight = Z.ONE;
  private Z mRightDen = Z.ZERO;
  private CR mBest = CR.ONE;

  private static CR distance(final Z p, final Z q) {
    return HALF_PI.multiply(CR.valueOf(q)).subtract(CR.valueOf(p));
  }

  // At an odd pole q*pi/2 we require |p - q*pi/2| < atan(1/p) < 1/p.
  // Since p >= q, the reduced fraction is a convergent or intermediate
  // convergent of pi/2. Visit these in increasing numerator order.
  private void advance() {
    final Z p = mLeft.add(mRight);
    final Z q = mLeftDen.add(mRightDen);
    final int bits = 2 * p.bitLength() + 4;
    final Z delta = HALF_PI.getApprox(-bits).multiply(q).subtract(p.shiftLeft(bits));
    final boolean lower = delta.abs().compareTo(q) > 0 ? delta.signum() > 0 : distance(p, q).compareTo(CR.ZERO) > 0;
    if (lower) {
      mLeft = p;
      mLeftDen = q;
    } else {
      mRight = p;
      mRightDen = q;
    }
    if (q.isOdd() && delta.abs().subtract(q).multiply(p).bitLength() <= bits) {
      final CR d = distance(p, q).abs();
      // Only odd multiples preserve the pole. Merge them by numerator.
      for (Z k = Z.ONE; ; k = k.add(2)) {
        final CR angle = d.multiply(CR.valueOf(k));
        final Z n = p.multiply(k);
        if (angle.compareTo(CR.ONE) >= 0 || angle.tan().multiply(CR.valueOf(n)).compareTo(CR.ONE) >= 0) {
          break;
        }
        mCandidates.put(n, q.multiply(k));
      }
    }
  }

  private Z select(final int sign) {
    while (true) {
      while (mCandidates.isEmpty() || mCandidates.firstKey().compareTo(mLeft.add(mRight)) >= 0) {
        advance();
      }
      final Z p = mCandidates.firstKey();
      final CR d = distance(p, mCandidates.remove(p));
      final int side = d.compareTo(CR.ZERO);
      if (sign == 0) {
        return side > 0 ? p : p.negate();
      }
      if (side == sign) {
        final CR reciprocal = d.abs().tan().multiply(CR.valueOf(p));
        if (reciprocal.compareTo(mBest) < 0) {
          mBest = reciprocal;
          return p;
        }
      }
    }
  }

  /**
   * Return the next record index on the specified side.
   * @param maximum true for maxima, false for minima
   * @return record index
   */
  protected Z nextRecord(final boolean maximum) {
    return select(maximum ? 1 : -1);
  }

  @Override
  public Z next() {
    return select(0);
  }
}
