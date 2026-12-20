package irvine.oeis.a069;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A069259 Limit of A069258(k,n) = number of partitions of 2*k into k-n prime parts, as k tends to infinity.
 * @author Sean A. Irvine
 */
public class A069259 extends EulerTransform {

  /** Construct the sequence. */
  public A069259() {
    super(0);
  }

  @Override
  protected Z advance() {
    return Predicates.PRIME.is(mN + 2L) ? Z.ONE : Z.ZERO;
  }

  @Override
  public Z next() {
    if (mN == 0) {
      super.next();
      return Z.ONE;
    }
    final Z t = super.next();
    super.next();
    return t;
  }
}
