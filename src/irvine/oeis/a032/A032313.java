package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032313 "EGJ" (unordered, element, labeled) transform of 2,1,1,1...
 * @author Sean A. Irvine
 */
public class A032313 extends A032312 {

  /** Construct the sequence. */
  public A032313() {
    super(k -> k == 1 ? Z.TWO : Z.ONE);
  }
}
