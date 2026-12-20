package irvine.oeis.a033;

import java.util.HashSet;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A033808 All slopes (a(n)-a(m))/(n-m) are distinct; generated from 0 by greedy algorithm.
 * @author Sean A. Irvine
 */
public class A033808 extends CachedSequence {

  private final HashSet<Q> mSeen = new HashSet<>();

  /** Construct the sequence. */
  public A033808() {
    super(0);
  }

  private boolean isOk(final Z t, final int n) {
    for (int k = 0; k < n; ++k) {
      if (mSeen.contains(new Q(t.subtract(a(k)), n - k))) {
        return false;
      }
    }
    // Two equal new slopes would also equal the slope between the old endpoints.
    for (int k = 0; k < n; ++k) {
      mSeen.add(new Q(t.subtract(a(k)), n - k));
    }
    return true;
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    while (values().size() < n) {
      a(values().size());
    }
    Z t = n == 0 ? Z.ZERO : a(n - 1).add(1);
    while (!isOk(t, n)) {
      t = t.add(1);
    }
    return t;
  }
}
