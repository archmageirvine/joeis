package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032315 "EGJ" (unordered, element, labeled) transform of 1,2,3,4,...
 * @author Sean A. Irvine
 */
public class A032315 extends A032312 {

  /** Construct the sequence. */
  public A032315() {
    super(Z::valueOf);
  }
}
