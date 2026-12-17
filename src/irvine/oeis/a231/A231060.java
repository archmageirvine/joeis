package irvine.oeis.a231;

import irvine.oeis.array.NeighborColorArrays;
import irvine.oeis.triangle.ArraySelector;

/**
 * A231060 Number of nX5 0..3 arrays x(i,j) with each element horizontally or vertically next to at least one element with value (x(i,j)+1) mod 4, no adjacent elements equal, and upper left element zero.
 * @author Gregory Morse
 */
public class A231060 extends ArraySelector {

  /** Construct the sequence. */
  public A231060() {
    super(1, new NeighborColorArrays(4, NeighborColorArrays.Moves.ORTHOGONAL, NeighborColorArrays.Rule.SUCCESSOR, true), 1, 1, n -> new int[] {n, 5}, true);
  }
}
