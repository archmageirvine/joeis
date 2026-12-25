package irvine.oeis.a324;

import irvine.oeis.triangle.PermutationDiagonalTotals;

/**
 * A324225 Total number T(n,k) of 1's in falling diagonals with index k in all n X n permutation matrices; triangle T(n,k), n&gt;=1, 1-n&lt;=k&lt;=n-1, read by rows.
 * @author Gregory Morse
 */
public class A324225 extends PermutationDiagonalTotals {

  /** Construct the sequence. */
  public A324225() {
    super(false);
  }
}
