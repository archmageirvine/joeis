package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032223 "DGJ" (bracelet, element, labeled) transform of 2,1,1,1...
 * @author Sean A. Irvine
 */
public class A032223 extends A032209 {

  /** Construct the sequence. */
  public A032223() {
    super(Distinct.ELEMENTS, k -> k == 1 ? Z.TWO : Z.ONE);
  }
}
