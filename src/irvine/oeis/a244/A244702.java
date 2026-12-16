package irvine.oeis.a244;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A244702 T(n,k)=Number of length n+4 0..k arrays with no five consecutive elements with pattern ababa or abbba (with a!=b) and new values 0..k introduced in 0..k order.
 * @author Gregory Morse
 */
public class A244702 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A244702() {
    super(true, "ababa", "abbba");
  }
}
