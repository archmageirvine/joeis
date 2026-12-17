package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032063 "BGK" (reversible, element, unlabeled) transform of 1,2,3,4,...
 * @author Sean A. Irvine
 */
public class A032063 extends DistinctElementTransform {

  /** Construct the sequence. */
  public A032063() {
    super(0, Order.REVERSIBLE, false, 0, Z::valueOf);
  }
}
