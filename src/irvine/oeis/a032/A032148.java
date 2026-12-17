package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032148 "CGJ" (necklace, element, labeled) transform of 2,1,1,1...
 * @author Sean A. Irvine
 */
public class A032148 extends A032144 {

  /** Construct the sequence. */
  public A032148() {
    super(Distinct.ELEMENTS, k -> k == 1 ? Z.TWO : Z.ONE);
  }
}
