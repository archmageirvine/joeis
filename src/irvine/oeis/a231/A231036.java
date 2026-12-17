package irvine.oeis.a231;

import irvine.oeis.array.NeighborColorArrays;
import irvine.oeis.triangle.ArraySelector;

/**
 * A231036 Number of nX7 0..2 arrays x(i,j) with each element horizontally, diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 3 and at least one element with value (x(i,j)-1) mod 3, and upper left element zero.
 * @author Gregory Morse
 */
public class A231036 extends ArraySelector {

  /** Construct the sequence. */
  public A231036() {
    super(1, new NeighborColorArrays(3, NeighborColorArrays.Moves.HORIZONTAL_DIAGONALS, NeighborColorArrays.Rule.BOTH, false), 1, 1, n -> new int[] {n, 7}, true);
  }
}
