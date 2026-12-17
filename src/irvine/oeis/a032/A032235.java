package irvine.oeis.a032;

import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032235 Number of dyslexic rooted compound windmills with n nodes where any 2 submills extending from the same node are different.
 * @author Sean A. Irvine
 */
public class A032235 extends DistinctElementTransform {

  protected A032235(final int shift) {
    super(1, Order.BRACELET, false, Distinct.ELEMENTS, shift, null);
  }

  /** Construct the sequence. */
  public A032235() {
    this(1);
  }
}
