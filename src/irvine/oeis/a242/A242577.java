package irvine.oeis.a242;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A242577 Number of length n+3 0..n arrays with no four elements in a row with pattern aabb (with a!=b) and new values 0..n introduced in 0..n order.
 * @author Gregory Morse
 */
public class A242577 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A242577() {
    super(false, "aabb");
  }
}
