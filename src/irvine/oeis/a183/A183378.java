package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183378 Number of nX5 binary arrays with no element equal to the mod 3 sum of its king-move neighbors.
 * @author Gregory Morse
 */
public class A183378 extends ArraySelector {

  /** Construct the sequence. */
  public A183378() {
    super(1, new NeighborResidueArray(2, 3, NeighborResidueArray.Rule.UNEQUAL_KING, 1), 1, 1, n -> new int[] {n, 5}, true);
  }
}
