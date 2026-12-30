package irvine.oeis.a126;

import irvine.oeis.triangle.MarkedPlaneTreeRows;

/**
 * A126191 Triangle read by rows: number of 0-1-2 trees (i.e., ordered trees with vertices of outdegrees 0, 1, or 2) with n edges and exactly k vertices that have 2 children, both being leaves (n &gt;= 0, 0 &lt;= k &lt;= floor((n+2)/4)).
 * @author Gregory Morse
 */
public class A126191 extends MarkedPlaneTreeRows {

  /** Construct the sequence. */
  public A126191() {
    super(0, 0, n -> (n + 2) / 4, Mark.BINARY_CHERRY);
  }
}
