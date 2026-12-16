package irvine.oeis.a244;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A244693 Number of length n+4 0..n arrays with no five consecutive elements with pattern ababa or abbba (with a!=b) and new values 0..n introduced in 0..n order.
 * @author Gregory Morse
 */
public class A244693 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A244693() {
    super(false, "ababa", "abbba");
  }
}
