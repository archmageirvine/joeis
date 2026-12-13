package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A343780 If n good guys followed by n bad guys stand in a circle, a(n) is the least q such that executing every q-th person gets all bad guys first.
 * @author Gregory Morse
 */
public class A343780 extends Sequence1 {

  private int mN = 0;

  private static final class Constraint {
    private final int mLeft;
    private final int mRight;
    private final int mSize;
    private final Z mPeriod;
    private final int mDelta;
    private final int mCount;
    private final boolean mBackward;
    private final Constraint mNext;

    private Constraint(final int n, final int left, final int right, final Z period) {
      mLeft = left;
      mRight = right;
      mPeriod = period;
      final int leftGcd = Functions.GCD.i(left, period.mod(left));
      final int rightGcd = Functions.GCD.i(right, period.mod(right));
      // Prefer the end with fewer compatible moves on average.
      mBackward = left > right && (right + 1L - n) * leftGcd <= (left - (long) n) * rightGcd;
      mSize = mBackward ? right : left;
      mDelta = (int) period.mod(mSize);
      mCount = mSize / (mBackward ? rightGcd : leftGcd);
      mNext = left == right ? null : new Constraint(n, left - (mBackward ? 0 : 1), right + (mBackward ? 1 : 0), period.multiply(mCount));
    }
  }

  private static final class Search {
    private final int mGood;
    private Z mLower = Z.ZERO;
    private Z mUpper;
    private boolean mFound;

    private Search(final int n) {
      mGood = n;
    }

    private void hit(final Z candidate) {
      if (candidate.compareTo(mLower) >= 0 && candidate.compareTo(mUpper) <= 0) {
        mFound = true;
        mUpper = candidate;
      }
    }

    private void search(final Constraint constraint, final int before, final int after, final Z residue) {
      // Only this residue lies below the current bound. Finish the gap directly.
      if (residue.add(constraint.mPeriod).compareTo(mUpper) > 0) {
        if (residue.compareTo(mLower) < 0) {
          return;
        }
        long position = before;
        for (int k = constraint.mLeft; k >= constraint.mRight; --k) {
          position = (position + residue.mod(k)) % k;
          if (position < mGood) {
            return;
          }
        }
        if (position == after) {
          hit(residue);
        }
        return;
      }

      // Lift the known residue of the count minus one to its next modulus.
      final int size = constraint.mSize;
      long step = residue.mod(size);
      for (int i = 0; i < constraint.mCount; ++i) {
        if (constraint.mNext == null) {
          if ((before + step) % size == after) {
            hit(residue.add(constraint.mPeriod.multiply(i)));
            return;
          }
        } else if (constraint.mBackward) {
          // A predecessor's removal rank lies in [n, size]. In this range
          // every residue uniquely determines the rank, if it is possible.
          final long previous = after - step;
          final int position = (int) (previous <= 0 ? previous + size : previous);
          if (position >= mGood) {
            final Z candidate = residue.add(constraint.mPeriod.multiply(i));
            if (candidate.compareTo(mUpper) > 0) {
              return;
            }
            search(constraint.mNext, before, position, candidate);
          }
        } else {
          final int position = (int) ((before + step) % size);
          if (position >= mGood) {
            final Z candidate = residue.add(constraint.mPeriod.multiply(i));
            if (candidate.compareTo(mUpper) > 0) {
              return;
            }
            search(constraint.mNext, position, after, candidate);
          }
        }
        step += constraint.mDelta;
        if (step >= size) {
          step -= size;
        }
      }
    }

    private Z minimum() {
      final int size = Math.multiplyExact(mGood, 2);
      final Constraint first = new Constraint(mGood, size, mGood + 1, Z.ONE);
      Z period = Z.ONE;
      for (long k = mGood + 1L; k <= size; ++k) {
        period = Functions.LCM.z(period, Z.valueOf(k));
      }
      // Counting by the full period removes the last person on every pass.
      final Z cap = period.subtract(1);
      Z limit = Z.ONE.shiftLeft(mGood + mGood / 4 + 1).min(cap);
      while (true) {
        mUpper = limit;
        mFound = limit.equals(cap);
        search(first, 0, mGood, Z.ZERO);
        if (mFound) {
          return mUpper.add(1);
        }
        mLower = limit.add(1);
        limit = limit.shiftLeft(2).min(cap);
      }
    }
  }

  @Override
  public Z next() {
    return new Search(++mN).minimum();
  }
}
