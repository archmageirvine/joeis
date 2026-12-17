package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032211 "DFJ" (bracelet, size, labeled) transform of 1,2,3,4...
 * @author Sean A. Irvine
 */
public class A032211 extends A032209 {

  /** Construct the sequence. */
  public A032211() {
    super(Distinct.SIZES, Z::valueOf);
  }
}
