package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032316 "EGJ" (unordered, element, labeled) transform of 1,3,5,7...
 * @author Sean A. Irvine
 */
public class A032316 extends A032312 {

  /** Construct the sequence. */
  public A032316() {
    super(k -> Z.valueOf(2L * k - 1));
  }
}
