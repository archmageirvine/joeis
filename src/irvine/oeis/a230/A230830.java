package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;
import irvine.oeis.triangle.ArraySelector;

/**
 * A230830 Number of nX7 0..3 arrays x(i,j) with each element horizontally, vertically or antidiagonally next to at least one element with value (x(i,j)+1) mod 4 and at least one element with value (x(i,j)-1) mod 4, no adjacent elements equal, and upper left element zero.
 * @author Gregory Morse
 */
public class A230830 extends ArraySelector {

  /** Construct the sequence. */
  public A230830() {
    super(1, new NeighborColorArrays(4, NeighborColorArrays.Moves.TRIANGULAR, NeighborColorArrays.Rule.BOTH, true), 1, 1, n -> new int[] {n, 7}, true);
  }
}
