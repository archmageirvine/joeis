package irvine.oeis.a231;

import irvine.oeis.array.NeighborColorArrays;
import irvine.oeis.triangle.ArraySelector;

/**
 * A231111 Number of 5Xn 0..3 arrays x(i,j) with each element horizontally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, no adjacent elements equal, and upper left element zero.
 * @author Gregory Morse
 */
public class A231111 extends ArraySelector {

  /** Construct the sequence. */
  public A231111() {
    super(1, new NeighborColorArrays(4, NeighborColorArrays.Moves.SLANTED, NeighborColorArrays.Rule.SUCCESSOR, true), 1, 1, n -> new int[] {5, n}, true);
  }
}
