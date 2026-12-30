package irvine.oeis.a077;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A077483 Numerator of the probability P(n) of the occurrence of a 2D self-trapping walk of length n.
 * @author Gregory Morse
 */
public class A077483 extends AbstractSequence {

  private final int mDegree;
  private int mN;
  private int[] mDelta;
  private int[] mPath;
  private int[] mVisited;
  private int[] mDistance;
  private int[] mWeight;
  private long[] mCounts;

  protected A077483(final int dimension) {
    super(4 * dimension - 1);
    mDegree = 2 * dimension;
    mN = getOffset() - 1;
  }

  /** Construct the sequence. */
  public A077483() {
    this(2);
  }

  // The walk is stored in reverse. In forward order precisely the sites
  // with larger indices have already been visited when choosing a step.
  private void record() {
    int index = 0;
    for (int i = 1; i < mN; ++i) {
      final int p = mPath[i];
      int choices = mDegree;
      for (final int d : mDelta) {
        if (mVisited[p + d] > i) {
          --choices;
        }
      }
      index += mWeight[choices];
    }
    mCounts[index] = Math.incrementExact(mCounts[index]);
  }

  private void search(final int p, final int depth, final int missing, final int axes) {
    // At least two steps separate visits to distinct neighbours of the trap.
    if (missing > 0 && mDistance[p] - 1 + 2 * (missing - 1) > mN - depth) {
      return;
    }
    if (depth == mN) {
      if (missing == 0) {
        record();
      }
      return;
    }
    // First use of each axis is positive, in order of the axes.
    final int limit = Math.min(mDegree, axes + 1);
    for (int i = 0; i < limit; ++i) {
      final int q = p + mDelta[i];
      if (mVisited[q] == 0) {
        mVisited[q] = depth + 1;
        mPath[depth + 1] = q;
        search(q, depth + 1, missing - (mDistance[q] == 1 ? 1 : 0), i == axes ? axes + 2 : axes);
        mVisited[q] = 0;
      }
    }
  }

  protected Q probability() {
    ++mN;
    final int side = 2 * mN + 3;
    int volume = 1;
    mDelta = new int[mDegree];
    for (int i = 0; i < mDegree; i += 2) {
      mDelta[i] = volume;
      mDelta[i + 1] = -volume;
      volume = Math.multiplyExact(volume, side);
    }
    mDistance = new int[volume];
    for (int i = 0; i < volume; ++i) {
      for (int j = i, k = 0; k < mDegree; j /= side, k += 2) {
        mDistance[i] += Math.abs(j % side - side / 2);
      }
    }
    // Encode the exponents of 2, 3 and 5 in each probability denominator.
    final int radix = 2 * mN;
    mWeight = new int[] {0, 0, 1, radix, 2, radix * mN};
    mCounts = new long[radix * mN * (mDegree == 4 ? 1 : mN)];
    mVisited = new int[volume];
    mPath = new int[mN + 1];
    final int origin = volume / 2;
    mVisited[origin] = -1;
    search(origin, 0, mDegree, 0);
    Q sum = Q.ZERO;
    for (int i = 0; i < mCounts.length; ++i) {
      if (mCounts[i] != 0) {
        final Z den = Z.FIVE.pow(i / radix / mN).multiply(Z.THREE.pow(i / radix % mN)).shiftLeft(i % radix);
        sum = sum.add(new Q(Z.valueOf(mCounts[i]), den));
      }
    }
    // Restore signed axis permutations and divide by the first-step degree.
    return sum.multiply(mDegree == 4 ? 2 : 8);
  }

  @Override
  public Z next() {
    final Q p = probability();
    return p.multiply(Z.valueOf(mDegree - 1).pow(mN - 1)).num();
  }
}
