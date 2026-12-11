package irvine.oeis.a178;

import irvine.oeis.NeighborSumImageRank;
import irvine.oeis.NeighborSumImageRank.Constraint;
import irvine.oeis.triangle.LambdaArray;

/**
 * A178926 T(n,k)=Log base 2 of the number of nXk binary arrays with no element equal to the modulo 2 sum of its diagonal and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A178926 extends LambdaArray {

  /** Construct the sequence. */
  public A178926() {
    super(1, 1, 1, -1, (n, k) -> NeighborSumImageRank.logCount(n, k, Constraint.DIAGONALS));
  }
}
