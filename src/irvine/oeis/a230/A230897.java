package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;
import irvine.oeis.triangle.ArraySelector;

/**
 * A230897 Number of nX6 0..3 arrays x(i,j) with each element horizontally or vertically next to at least one element with value (x(i,j)+1) mod 4 and at least one element with value (x(i,j)-1) mod 4, no adjacent elements equal, and upper left element zero.
 * @author Gregory Morse
 */
public class A230897 extends ArraySelector {

  /** Construct the sequence. */
  public A230897() {
    super(1, new NeighborColorArrays(4, NeighborColorArrays.Moves.ORTHOGONAL, NeighborColorArrays.Rule.BOTH, true), 1, 1, n -> new int[] {n, 6}, true);
  }
}
