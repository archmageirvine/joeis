package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032016 "AGJ" (ordered, elements, labeled) transform of 1,2,3,4,...
 * @author Sean A. Irvine
 */
public class A032016 extends A032000 {

  /** Construct the sequence. */
  public A032016() {
    super(Order.LINEAR, Distinct.ELEMENTS, Z::valueOf);
  }
}
