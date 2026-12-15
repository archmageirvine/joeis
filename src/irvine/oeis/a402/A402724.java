package irvine.oeis.a402;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402724 allocated for Alper Ferudun.
 * @author Sean A. Irvine
 */
public class A402724 extends Sequence1 {

  private final ArrayList<Integer> mA = new ArrayList<>();
  private final ArrayList<Integer> mCounts = new ArrayList<>();
  private int mLargest = 1;

  /** Construct the sequence. */
  public A402724() {
    mA.add(1);
    mCounts.add(0);
    mCounts.add(1);
  }

  @Override
  public Z next() {
    final int x = mA.get(mA.size() - 1);
    final int r = mA.get(mCounts.get(x) - 1);
    final int next = r == mLargest ? x + 1 : Math.min(r, x + 1);
    mA.add(next);
    mLargest = Math.max(mLargest, next);
    while (mCounts.size() <= next) {
      mCounts.add(0);
    }
    mCounts.set(next, mCounts.get(next) + 1);
    return Z.valueOf(x);
  }
}
