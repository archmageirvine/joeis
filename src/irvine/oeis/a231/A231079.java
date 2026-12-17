package irvine.oeis.a231;

import irvine.oeis.array.NeighborColorArrays;
import irvine.oeis.triangle.ArraySelector;

/**
 * A231079 Number of n X 6 0..3 arrays x(i,j) with each element horizontally, diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4 and at least one element with value (x(i,j)-1) mod 4, and upper left element zero.
 * @author Gregory Morse
 */
public class A231079 extends ArraySelector {

  /** Construct the sequence. */
  public A231079() {
    super(1, new NeighborColorArrays(4, NeighborColorArrays.Moves.HORIZONTAL_DIAGONALS, NeighborColorArrays.Rule.BOTH, false), 1, 1, n -> new int[] {n, 6}, true);
  }
}
