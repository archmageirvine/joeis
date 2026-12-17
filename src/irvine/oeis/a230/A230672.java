package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;
import irvine.oeis.triangle.ArraySelector;

/**
 * A230672 Number of n X 5 0..2 arrays x(i,j) with each element horizontally, diagonally or antidiagonally next to at least one element with value 2-x(i,j).
 * @author Gregory Morse
 */
public class A230672 extends ArraySelector {

  /** Construct the sequence. */
  public A230672() {
    super(1, new NeighborColorArrays(3, NeighborColorArrays.Moves.HORIZONTAL_DIAGONALS, NeighborColorArrays.Rule.COMPLEMENT, false), 1, 1, n -> new int[] {n, 5}, true);
  }
}
