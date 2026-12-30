package irvine.oeis.a233;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a020.A020330;

/**
 * A233420 Minimal number of c-squares (A020330) and/or 1's which add to n.
 * @author Gregory Morse
 */
public class A233420 extends Sequence1 {

  private final A020330 mSquares = new A020330();
  private final ArrayList<Integer> mCounts = new ArrayList<>();
  private final ArrayList<Integer> mParts = new ArrayList<>();
  private Z mNext = Z.ONE;

  /** Construct the sequence. */
  public A233420() {
    mCounts.add(0);
  }

  @Override
  public Z next() {
    final int n = mCounts.size();
    if (mNext.equals(Z.valueOf(n))) {
      mParts.add(n);
      mNext = mSquares.next();
    }
    int best = n;
    for (final int k : mParts) {
      best = Math.min(best, 1 + mCounts.get(n - k));
    }
    mCounts.add(best);
    return Z.valueOf(best);
  }
}
