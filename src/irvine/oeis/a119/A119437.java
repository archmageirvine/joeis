package irvine.oeis.a119;

import irvine.math.lattice.GridPointLines;
import irvine.oeis.triangle.LambdaTable;

/**
 * A119437 Table T(n,k) = number of lines through exactly k points of an n X n grid of points.
 * @author Gregory Morse
 */
public class A119437 extends LambdaTable {

  /** Construct the sequence. */
  public A119437() {
    super(2, 2, n -> new Integer[] {2, n}, (n, k) -> GridPointLines.lines(n, n, k));
  }
}
