package irvine.oeis.a034;

import java.util.TreeSet;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A034798 Value of n considered as a game.
 * @author Sean A. Irvine
 */
public class A034798 extends CachedSequence {

  /** Construct the sequence. */
  public A034798() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final long n = index.longValueExact();
    final TreeSet<Long> t = new TreeSet<>();
    long u = n;
    int k = 0;
    while (u != 0) {
      if ((u & 1) == 1) {
        t.add(a(k).longValueExact());
      }
      u >>>= 1;
      ++k;
    }
    return Z.valueOf(LongUtils.mex(t));
  }
}
