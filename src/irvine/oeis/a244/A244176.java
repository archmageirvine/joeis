package irvine.oeis.a244;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A244176 Number of length n+4 0..n arrays with no five consecutive elements with pattern ababa or abbba (possibly a=b) and new values 0..n introduced in 0..n order.
 * @author Gregory Morse
 */
public class A244176 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A244176() {
    super(false, "ababa", "abbba", "aaaaa");
  }
}
