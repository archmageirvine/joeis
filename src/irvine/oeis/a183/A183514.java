package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183514
 * @author Gregory Morse
 */
public class A183514 extends ArraySelector {

  /** Construct the sequence. */
  public A183514() {
    super(1, new NeighborResidueArray(2, 2, NeighborResidueArray.Rule.EQUAL_CROSS_OR_DIAGONAL, 1), 1, 1, n -> new int[] {n, 6}, true);
  }
}
