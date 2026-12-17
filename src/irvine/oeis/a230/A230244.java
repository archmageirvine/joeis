package irvine.oeis.a230;

import irvine.oeis.array.NeighborColorArrays;
import irvine.oeis.triangle.ArraySelector;

/**
 * A230244 Number of n X n 0..3 arrays x(i,j) with each element horizontally or vertically next to at least one element with value (x(i,j)+1) mod 4, and upper left element zero.
 * @author Gregory Morse
 */
public class A230244 extends ArraySelector {

  /** Construct the sequence. */
  public A230244() {
    super(1, new NeighborColorArrays(4, NeighborColorArrays.Moves.ORTHOGONAL, NeighborColorArrays.Rule.SUCCESSOR, false), 1, 1, n -> new int[] {n, n}, true);
  }
}
