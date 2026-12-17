package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032224 "DGJ" (bracelet, element, labeled) transform of 1,2,3,4...
 * @author Sean A. Irvine
 */
public class A032224 extends A032209 {

  /** Construct the sequence. */
  public A032224() {
    super(Distinct.ELEMENTS, Z::valueOf);
  }
}
