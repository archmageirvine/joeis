package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;
import irvine.oeis.triangle.ArraySelector;

/**
 * A230519 Number of n X n 0..2 arrays x(i,j) with each element horizontally, vertically, diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 3, and upper left element zero.
 * @author Gregory Morse
 */
public class A230519 extends ArraySelector {

  /** Construct the sequence. */
  public A230519() {
    super(1, new NeighborColorArrays(3, NeighborColorArrays.Moves.KING, NeighborColorArrays.Rule.SUCCESSOR, false), 1, 1, n -> new int[] {n, n}, true);
  }
}
