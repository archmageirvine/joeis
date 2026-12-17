package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032222 "DGJ" (bracelet, element, labeled) transform of 2,2,2,2...
 * @author Sean A. Irvine
 */
public class A032222 extends A032209 {

  /** Construct the sequence. */
  public A032222() {
    super(Distinct.ELEMENTS, k -> Z.TWO);
  }
}
