package irvine.oeis.a209;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209015 Number of nX4 0..3 arrays with no element equal the average of immediate neighbors vertically above, diagonally above and left, and horizontally left of it.
 * @author Gregory Morse
 */
public class A209015 extends ArraySelector {

  /** Construct the sequence. */
  public A209015() {
    super(1, new NeighborResidueArray(4, 4, NeighborResidueArray.Rule.UNEQUAL_NW_DIAGONAL_AVERAGE, 1), 1, 1, n -> new int[] {n, 4}, true);
  }
}
