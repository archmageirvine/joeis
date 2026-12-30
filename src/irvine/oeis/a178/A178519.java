package irvine.oeis.a178;

import irvine.oeis.triangle.MarkedPlaneTreeRows;

/**
 * A178519 Triangle read by rows: T(n,k) is the number of ordered trees with n edges and having k vertices of outdegree 2 that have (two) leaves as their (two) children.
 * @author Gregory Morse
 */
public class A178519 extends MarkedPlaneTreeRows {

  /** Construct the sequence. */
  public A178519() {
    super(0, 0, n -> n == 2 ? 1 : n / 3, Mark.CHERRY);
  }
}
