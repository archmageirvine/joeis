package irvine.oeis.a402;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402726 allocated for Alper Ferudun.
 * @author Sean A. Irvine
 */
public class A402726 extends Sequence1 {

  private final ArrayList<Integer> mA = new ArrayList<>();
  private final Map<Integer, Integer> mCounts = new HashMap<>();
  private int mX = 1;
  private int mLargest = 1;

  @Override
  public Z next() {
    final int x = mX;
    mA.add(x);
    final int count = mCounts.merge(x, 1, Integer::sum);
    mLargest = Math.max(mLargest, x);
    final int r = mA.get(count - 1);
    mX = r > x || r == mLargest ? x + 1 : 1;
    return Z.valueOf(x);
  }
}
