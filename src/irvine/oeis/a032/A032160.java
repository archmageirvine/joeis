package irvine.oeis.a032;

import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032160 Number of rooted compound windmills with n nodes where any 2 submills extending from the same node are different.
 * @author Sean A. Irvine
 */
public class A032160 extends DistinctElementTransform {

  protected A032160(final int shift) {
    super(1, Order.CYCLIC, false, Distinct.ELEMENTS, shift, null);
  }

  /** Construct the sequence. */
  public A032160() {
    this(1);
  }
}
