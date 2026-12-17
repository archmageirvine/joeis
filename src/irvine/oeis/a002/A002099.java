package irvine.oeis.a002;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DistinctBlockSizes;

/**
 * A002099 G.f.: -1 + Product_{k&gt;=1} (1 + prime(k)*x^prime(k)).
 * @author Sean A. Irvine
 */
public class A002099 extends DistinctBlockSizes {

  private boolean mFirst = true;

  /** Construct the sequence. */
  public A002099() {
    super(false, k -> Predicates.PRIME.is(k) ? k : 0);
  }

  @Override
  public Z next() {
    final Z t = super.next();
    if (mFirst) {
      mFirst = false;
      return t.subtract(1);
    }
    return t;
  }
}
