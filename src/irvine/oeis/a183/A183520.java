package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183520
 * @author Gregory Morse
 */
public class A183520 extends ArraySelector {

  /** Construct the sequence. */
  public A183520() {
    super(1, new NeighborResidueArray(3, 3, NeighborResidueArray.Rule.EQUAL_CROSS_OR_DIAGONAL, 1), 1, 1, n -> new int[] {n, 3}, true);
  }
}
