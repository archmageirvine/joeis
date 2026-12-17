package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032149 "CGJ" (necklace, element, labeled) transform of 1,2,3,4...
 * @author Sean A. Irvine
 */
public class A032149 extends A032144 {

  /** Construct the sequence. */
  public A032149() {
    super(Distinct.ELEMENTS, Z::valueOf);
  }
}
