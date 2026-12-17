package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032137 "CFJ" (necklace, size, labeled) transform of 1,3,5,7...
 * @author Sean A. Irvine
 */
public class A032137 extends A032134 {

  /** Construct the sequence. */
  public A032137() {
    super(k -> Z.valueOf(2L * k - 1));
  }
}
