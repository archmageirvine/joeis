package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032014 "AGJ" (ordered, elements, labeled) transform of 2,2,2,2,...
 * @author Sean A. Irvine
 */
public class A032014 extends A032000 {

  /** Construct the sequence. */
  public A032014() {
    super(Order.LINEAR, Distinct.ELEMENTS, k -> Z.TWO);
  }
}
