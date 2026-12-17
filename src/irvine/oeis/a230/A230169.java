package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;
import irvine.oeis.triangle.ArraySelector;

/**
 * A230169 Number of n X n 0..2 arrays x(i,j) with each element horizontally, vertically, diagonally or antidiagonally next to at least one element with value 2-x(i,j).
 * @author Gregory Morse
 */
public class A230169 extends ArraySelector {

  /** Construct the sequence. */
  public A230169() {
    super(1, new NeighborColorArrays(3, NeighborColorArrays.Moves.KING, NeighborColorArrays.Rule.COMPLEMENT, false), 1, 1, n -> new int[] {n, n}, true);
  }
}
