package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032147 "CGJ" (necklace, element, labeled) transform of 2,2,2,2...
 * @author Sean A. Irvine
 */
public class A032147 extends A032144 {

  /** Construct the sequence. */
  public A032147() {
    super(Distinct.ELEMENTS, k -> Z.TWO);
  }
}
