package irvine.oeis.a209;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209016
 * @author Gregory Morse
 */
public class A209016 extends ArraySelector {

  /** Construct the sequence. */
  public A209016() {
    super(1, new NeighborResidueArray(4, 4, NeighborResidueArray.Rule.UNEQUAL_NW_DIAGONAL_AVERAGE, 1), 1, 1, n -> new int[] {n, 5}, true);
  }
}
