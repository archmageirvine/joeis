package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183513
 * @author Gregory Morse
 */
public class A183513 extends ArraySelector {

  /** Construct the sequence. */
  public A183513() {
    super(1, new NeighborResidueArray(2, 2, NeighborResidueArray.Rule.EQUAL_CROSS_OR_DIAGONAL, 1), 1, 1, n -> new int[] {n, 5}, true);
  }
}
