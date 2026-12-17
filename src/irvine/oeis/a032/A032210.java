package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032210 "DFJ" (bracelet, size, labeled) transform of 2,1,1,1...
 * @author Sean A. Irvine
 */
public class A032210 extends A032209 {

  /** Construct the sequence. */
  public A032210() {
    super(Distinct.SIZES, k -> k == 1 ? Z.TWO : Z.ONE);
  }
}
