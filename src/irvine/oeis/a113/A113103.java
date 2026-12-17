package irvine.oeis.a113;

import irvine.oeis.triangle.MatrixPowerColumnTable;

/**
 * A113103 Square table T, read by antidiagonals, where T(n,k) gives the number of n-th generation descendents of a node labeled (k) in the tree of 5-tournament sequences.
 * @author Gregory Morse
 */
public class A113103 extends MatrixPowerColumnTable {

  /** Construct the sequence. */
  public A113103() {
    super(new A113106(), 0, 0, true);
  }
}
