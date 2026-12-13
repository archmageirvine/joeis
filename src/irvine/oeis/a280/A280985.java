package irvine.oeis.a280;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LeastUnusedPositiveSequence;

/**
 * A280985 a(1)=1, and then a(n) = smallest positive integer not occurring earlier in the sequence sharing some prime factor with at least one of a(n-1) and a(n+1).
 * @author Gregory Morse
 */
public class A280985 extends LeastUnusedPositiveSequence {

  private int mPrevious = 0;
  private boolean mNeedNeighbor = false;

  @Override
  protected int select() {
    int t = leastUnused();
    if (mNeedNeighbor) {
      t = Integer.MAX_VALUE;
      for (final Z p : Jaguar.factor(mPrevious).toZArray()) {
        t = Math.min(t, leastUnusedMultiple(p.intValueExact()));
      }
    }
    mNeedNeighbor = mPrevious != 0 && Functions.GCD.i(mPrevious, t) == 1;
    mPrevious = t;
    return t;
  }
}
