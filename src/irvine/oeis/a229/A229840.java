package irvine.oeis.a229;

import irvine.oeis.array.NeighborColorArrays;
import irvine.oeis.triangle.ArraySelector;

/**
 * A229840 Number of n X n 0..2 arrays x(i,j) with each element horizontally or vertically next to at least one element with value 2-x(i,j).
 * @author Gregory Morse
 */
public class A229840 extends ArraySelector {

  /** Construct the sequence. */
  public A229840() {
    super(1, new NeighborColorArrays(3, NeighborColorArrays.Moves.ORTHOGONAL, NeighborColorArrays.Rule.COMPLEMENT, false), 1, 1, n -> new int[] {n, n}, true);
  }
}
