package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183525
 * @author Gregory Morse
 */
public class A183525 extends ArraySelector {

  /** Construct the sequence. */
  public A183525() {
    super(1, new NeighborResidueArray(3, 3, NeighborResidueArray.Rule.EQUAL_CROSS_OR_DIAGONAL, 1), 1, 1, n -> new int[] {n, 8}, true);
  }
}
