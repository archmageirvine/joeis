package irvine.oeis.a126;

import irvine.oeis.triangle.MarkedPlaneTreeRows;

/**
 * A126218 Triangle read by rows: T(n,k) is the number of 0-1-2 trees (i.e., ordered trees with all vertices of outdegree at most two) with n edges and k pairs of adjacent vertices of outdegree 2.
 * @author Gregory Morse
 */
public class A126218 extends MarkedPlaneTreeRows {

  /** Construct the sequence. */
  public A126218() {
    super(0, 0, n -> Math.max(0, n / 2 - 1), Mark.BINARY_PAIR);
  }
}
