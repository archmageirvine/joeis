package irvine.oeis.a324;

import irvine.oeis.triangle.PermutationDiagonalTotals;

/**
 * A324224 Total number T(n,k) of 1's in falling diagonals with index k in all n X n permutation matrices divided by |k|!; triangle T(n,k), n&gt;=1, 1-n&lt;=k&lt;=n-1, read by rows.
 * @author Gregory Morse
 */
public class A324224 extends PermutationDiagonalTotals {

  /** Construct the sequence. */
  public A324224() {
    super(true);
  }
}
