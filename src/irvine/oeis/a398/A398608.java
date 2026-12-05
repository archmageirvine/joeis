package irvine.oeis.a398;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A398608 allocated for Robert Robbins.
 * @author Sean A. Irvine
 */
public class A398608 extends AbstractSequence {

  private long mN = 3;

  /** Construct the sequence. */
  public A398608() {
    super(4);
  }

  @Override
  public Z next() {
    ++mN;
    long cnt = 0;
    for (long p = mN / 2 + 1 - ((mN / 2) & 1); p < mN; p += 2) {
      if (Predicates.PRIME.is(p) && Predicates.PRIME.is(2 * mN - p)) {
        ++cnt;
      }
    }
    return Z.valueOf(cnt);
  }
}
