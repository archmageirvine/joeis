package irvine.oeis.a377;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A377091 a(0) = 0; thereafter a(n) is the least integer (in absolute value) not yet in the sequence such that the absolute difference between a(n-1) and a(n) is a square; in case of a tie, preference is given to the positive value.
 * such that the absolute difference between a(n-1) and a(n) is a square; in case of a tie, preference
 * is given to the positive value.
 * @author Gregory Morse
 */
public class A377091 extends Sequence0 {

  // Values inside the two complete signed intervals do not need to be retained.
  private final Set<Z> mFringe = new HashSet<>();
  private Z mTerm;
  private Z mPrevious;
  private Z mPositive = Z.ONE;
  private Z mNegative = Z.ONE;

  private static Z ceilSqrt(final Z n) {
    final Z r = n.sqrt();
    return r.square().equals(n) ? r : r.add(1);
  }

  private void updateMissing(final Z term) {
    if (term.signum() > 0) {
      while (mFringe.remove(mPositive)) {
        mPositive = mPositive.add(1);
      }
    } else {
      while (mFringe.remove(mNegative.negate())) {
        mNegative = mNegative.add(1);
      }
    }
  }

  private static boolean earlier(final Z a, final Z b) {
    final int compare = a.abs().compareTo(b.abs());
    return compare < 0 || compare == 0 && a.signum() > b.signum();
  }

  /**
   * Test whether the last term was selected by the positive-sign tie rule.
   * @return true for a tie
   */
  protected boolean isTie() {
    return mPrevious != null && mTerm.compareTo(mNegative) >= 0
      && !mFringe.contains(mTerm.negate()) && mPrevious.add(mTerm).abs().isSquare();
  }

  @Override
  public Z next() {
    if (mTerm == null) {
      mTerm = Z.ZERO;
    } else {
      final Z center = mTerm.abs();
      // Relative to |a(n-1)|, the two square directions split into three
      // streams of increasing magnitude. Multiplying by the old sign
      // restores the original candidates without changing their magnitudes.
      final int sign = mTerm.signum() < 0 ? -1 : 1;
      final Z same = sign > 0 ? mPositive : mNegative;
      final Z opposite = sign > 0 ? mNegative : mPositive;
      // Start each stream at its first possible unused magnitude.
      // All smaller magnitudes in that sign are already present.
      final Z[] squares = {
        ceilSqrt(same.subtract(center).max(0)).max(1),
        center.subtract(same).max(0).sqrt(),
        ceilSqrt(center.add(opposite))
      };
      while (true) {
        Z best = null;
        int stream = -1;
        for (int k = 0; k < squares.length; ++k) {
          if (!squares[k].isZero()) {
            final Z square = squares[k].square();
            final Z candidate = (k == 0 ? center.add(square) : center.subtract(square)).multiply(sign);
            if (best == null || earlier(candidate, best)) {
              best = candidate;
              stream = k;
            }
          }
        }
        if (mFringe.add(best)) {
          mPrevious = mTerm;
          mTerm = best;
          updateMissing(best);
          return best;
        }
        squares[stream] = squares[stream].add(stream == 1 ? -1 : 1);
      }
    }
    return mTerm;
  }
}
