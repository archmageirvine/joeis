package irvine.oeis.a208;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208795 Number of nX7 0..2 arrays with no element equal the average of immediate neighbors vertically above, diagonally above and left, and horizontally left of it.
 * @author Gregory Morse
 */
public class A208795 extends ArraySelector {

  /** Construct the sequence. */
  public A208795() {
    super(1, new NeighborResidueArray(3, 3, NeighborResidueArray.Rule.UNEQUAL_NW_DIAGONAL_AVERAGE, 1), 1, 1, n -> new int[] {n, 7}, true);
  }
}
