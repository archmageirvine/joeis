package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032054 "BGJ" (reversible, element, labeled) transform of 1,2,3,4...
 * @author Sean A. Irvine
 */
public class A032054 extends DistinctElementTransform {

  /** Construct the sequence. */
  public A032054() {
    super(0, Order.REVERSIBLE, true, 0, Z::valueOf);
  }
}
