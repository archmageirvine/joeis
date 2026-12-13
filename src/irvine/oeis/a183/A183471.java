package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183471
 * @author Gregory Morse
 */
public class A183471 extends ArraySelector {

  /** Construct the sequence. */
  public A183471() {
    super(1, new NeighborResidueArray(2, 2, NeighborResidueArray.Rule.EQUAL_EITHER_AXIS, 1), 1, 1, n -> new int[] {n, 6}, true);
  }
}
