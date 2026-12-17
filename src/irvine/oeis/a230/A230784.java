package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;
import irvine.oeis.triangle.ArraySelector;

/**
 * A230784 Number of nX4 0..3 arrays x(i,j) with each element horizontally, vertically, diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, and upper left element zero.
 * @author Gregory Morse
 */
public class A230784 extends ArraySelector {

  /** Construct the sequence. */
  public A230784() {
    super(1, new NeighborColorArrays(4, NeighborColorArrays.Moves.KING, NeighborColorArrays.Rule.SUCCESSOR, false), 1, 1, n -> new int[] {n, 4}, true);
  }
}
