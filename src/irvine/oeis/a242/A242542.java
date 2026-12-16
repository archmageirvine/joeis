package irvine.oeis.a242;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A242542 Number of length n+3 0..n arrays with no four elements in a row with pattern aabb (possibly a=b) and new values 0..n introduced in 0..n order.
 * @author Gregory Morse
 */
public class A242542 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A242542() {
    super(false, "aabb", "aaaa");
  }
}
