package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032212 "DFJ" (bracelet, size, labeled) transform of 1,3,5,7...
 * @author Sean A. Irvine
 */
public class A032212 extends A032209 {

  /** Construct the sequence. */
  public A032212() {
    super(Distinct.SIZES, k -> Z.valueOf(2L * k - 1));
  }
}
