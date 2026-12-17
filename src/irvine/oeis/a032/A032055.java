package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032055 "BGJ" (reversible, element, labeled) transform of 1,3,5,7...
 * @author Sean A. Irvine
 */
public class A032055 extends DistinctElementTransform {

  /** Construct the sequence. */
  public A032055() {
    super(0, Order.REVERSIBLE, true, 0, k -> Z.valueOf(2L * k - 1));
  }
}
