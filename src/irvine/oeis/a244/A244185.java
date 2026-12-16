package irvine.oeis.a244;

import irvine.oeis.RestrictedGrowthAvoidance;

/**
 * A244185 T(n,k)=Number of length n+4 0..k arrays with no five consecutive elements with pattern ababa or abbba (possibly a=b) and new values 0..k introduced in 0..k order.
 * @author Gregory Morse
 */
public class A244185 extends RestrictedGrowthAvoidance {

  /** Construct the sequence. */
  public A244185() {
    super(true, "ababa", "abbba", "aaaaa");
  }
}
