package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;
import irvine.oeis.triangle.ArraySelector;

/**
 * A230907 Number of nX5 0..3 arrays x(i,j) with each element horizontally, vertically or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, no adjacent elements equal, and upper left element zero.
 * @author Gregory Morse
 */
public class A230907 extends ArraySelector {

  /** Construct the sequence. */
  public A230907() {
    super(1, new NeighborColorArrays(4, NeighborColorArrays.Moves.TRIANGULAR, NeighborColorArrays.Rule.SUCCESSOR, true), 1, 1, n -> new int[] {n, 5}, true);
  }
}
