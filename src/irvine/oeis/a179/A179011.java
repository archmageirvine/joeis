package irvine.oeis.a179;

import irvine.oeis.NeighborSumImageRank;
import irvine.oeis.NeighborSumImageRank.Constraint;
import irvine.oeis.triangle.LambdaArray;

/**
 * A179011 T(n,k)=Log base 2 of the number of nXk binary arrays with no element equal to the modulo 2 sum of its knight-move neighbors.
 * @author Gregory Morse
 */
public class A179011 extends LambdaArray {

  /** Construct the sequence. */
  public A179011() {
    super(1, 1, 1, -1, (n, k) -> NeighborSumImageRank.logCount(n, k, Constraint.KNIGHT));
  }
}
