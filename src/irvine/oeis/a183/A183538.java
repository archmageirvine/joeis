package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183538
 * @author Gregory Morse
 */
public class A183538 extends ArraySelector {

  /** Construct the sequence. */
  public A183538() {
    super(1, new NeighborResidueArray(4, 4, NeighborResidueArray.Rule.EQUAL_CROSS_OR_DIAGONAL, 1), 1, 1, n -> new int[] {n, 4}, true);
  }
}
