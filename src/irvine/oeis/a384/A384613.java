package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A384613 Number of rooted ordered trees with n non-root nodes such that all leaf nodes can be k different colors where k is the degree of their parent node.
 * @author Gregory Morse
 */
public class A384613 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A384613() {
    super((k, s) -> RING.pow(RING.add(s, RING.monomial(Z.valueOf(k - 1), 0)), k));
  }
}
