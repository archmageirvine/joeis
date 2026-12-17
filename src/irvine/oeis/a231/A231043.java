package irvine.oeis.a231;

import irvine.oeis.array.NeighborColorArrays;
import irvine.oeis.triangle.ArraySelector;

/**
 * A231043 Number of n X n 0..3 arrays x(i,j) with each element horizontally, diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4 and at least one element with value (x(i,j)-1) mod 4, no adjacent elements equal, and upper left element zero.
 * @author Gregory Morse
 */
public class A231043 extends ArraySelector {

  /** Construct the sequence. */
  public A231043() {
    super(1, new NeighborColorArrays(4, NeighborColorArrays.Moves.HORIZONTAL_DIAGONALS, NeighborColorArrays.Rule.BOTH, true), 1, 1, n -> new int[] {n, n}, true);
  }
}
