package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032150 "CGJ" (necklace, element, labeled) transform of 1,3,5,7...
 * @author Sean A. Irvine
 */
public class A032150 extends A032144 {

  /** Construct the sequence. */
  public A032150() {
    super(Distinct.ELEMENTS, k -> Z.valueOf(2L * k - 1));
  }
}
