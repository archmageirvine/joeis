package irvine.oeis.a113;

import irvine.oeis.triangle.MatrixPowerColumnTable;

/**
 * A113081 Square table T, read by antidiagonals, where T(n,k) gives the number of n-th generation descendents of a node labeled (k), in the tree of 3-tournament sequences, for n&gt;=1.
 * node labeled (k), in the tree of 3-tournament sequences, for n&gt;=1.
 * @author Gregory Morse
 */
public class A113081 extends MatrixPowerColumnTable {

  /** Construct the sequence. */
  public A113081() {
    super(new A113084(), 0, 0, true);
  }
}
