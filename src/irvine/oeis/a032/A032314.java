package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032314 "EGJ" (unordered, element, labeled) transform of 3,3,3,3...
 * @author Sean A. Irvine
 */
public class A032314 extends A032312 {

  /** Construct the sequence. */
  public A032314() {
    super(k -> Z.THREE);
  }
}
