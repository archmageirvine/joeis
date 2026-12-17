package irvine.oeis.a231;

import irvine.oeis.array.NeighborColorArrays;
import irvine.oeis.triangle.ArraySelector;

/**
 * A231030 Number of n X 7 0..2 arrays x(i,j) with each element horizontally, vertically or antidiagonally next to at least one element with value (x(i,j)+1) mod 3 and at least one element with value (x(i,j)-1) mod 3, and upper left element zero.
 * @author Gregory Morse
 */
public class A231030 extends ArraySelector {

  /** Construct the sequence. */
  public A231030() {
    super(1, new NeighborColorArrays(3, NeighborColorArrays.Moves.TRIANGULAR, NeighborColorArrays.Rule.BOTH, false), 1, 1, n -> new int[] {n, 7}, true);
  }
}
