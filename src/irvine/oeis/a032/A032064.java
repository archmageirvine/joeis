package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032064 "BGK" (reversible, element, unlabeled) transform of 1,3,5,7,...
 * @author Sean A. Irvine
 */
public class A032064 extends DistinctElementTransform {

  /** Construct the sequence. */
  public A032064() {
    super(0, Order.REVERSIBLE, false, 0, k -> Z.valueOf(2L * k - 1));
  }
}
