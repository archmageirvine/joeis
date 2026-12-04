package irvine.oeis.a113;

import irvine.oeis.triangle.MatrixPowerColumnTable;

/**
 * A113092 Square table T, read by antidiagonals, where T(n,k) gives the number of n-th generation descendents of a node labeled (k) in the tree of 4-tournament sequences.
 * node labeled (k) in the tree of 4-tournament sequences.
 * @author Gregory Morse
 */
public class A113092 extends MatrixPowerColumnTable {

  /** Construct the sequence. */
  public A113092() {
    super(new A113095(), 0, 0, true);
  }
}
