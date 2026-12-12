package irvine.oeis.a179;

import irvine.oeis.NeighborSumImageRank;
import irvine.oeis.NeighborSumImageRank.Constraint;
import irvine.oeis.triangle.LambdaArray;

/**
 * A179008 T(n,k) is the base-2 logarithm of the number of n X k binary arrays with no adjacent elements having the mod 2 sum of their neighbors equal.
 * @author Gregory Morse
 */
public class A179008 extends LambdaArray {

  /** Construct the sequence. */
  public A179008() {
    super(1, 1, 1, -1, (n, k) -> NeighborSumImageRank.logCount(n, k, Constraint.ROOK_ALTERNATION));
  }
}
