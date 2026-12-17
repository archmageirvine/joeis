package irvine.oeis.a032;

import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032218 Number of dyslexic rooted compound windmills with n nodes where any 2 submills extending from the same node are different sizes.
 * @author Sean A. Irvine
 */
public class A032218 extends DistinctElementTransform {

  /** Construct the sequence. */
  public A032218() {
    super(1, Order.BRACELET, false, Distinct.SIZES, 1, null);
  }
}
