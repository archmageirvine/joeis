package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183379 Number of nX6 binary arrays with no element equal to the mod 3 sum of its king-move neighbors.
 * @author Gregory Morse
 */
public class A183379 extends ArraySelector {

  /** Construct the sequence. */
  public A183379() {
    super(1, new NeighborResidueArray(2, 3, NeighborResidueArray.Rule.UNEQUAL_KING, 1), 1, 1, n -> new int[] {n, 6}, true);
  }
}
