package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032017 "AGJ" (ordered, elements, labeled) transform of 1,3,5,7,...
 * @author Sean A. Irvine
 */
public class A032017 extends A032000 {

  /** Construct the sequence. */
  public A032017() {
    super(Order.LINEAR, Distinct.ELEMENTS, k -> Z.valueOf(2L * k - 1));
  }
}
