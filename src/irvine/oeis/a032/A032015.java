package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032015 "AGJ" (ordered, elements, labeled) transform of 2,1,1,1,...
 * @author Sean A. Irvine
 */
public class A032015 extends A032000 {

  /** Construct the sequence. */
  public A032015() {
    super(Order.LINEAR, Distinct.ELEMENTS, k -> k == 1 ? Z.TWO : Z.ONE);
  }
}
