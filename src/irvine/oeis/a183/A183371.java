package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183371 Number of nX4 binary arrays with no element equal to the mod 3 sum of its diagonal and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A183371 extends ArraySelector {

  /** Construct the sequence. */
  public A183371() {
    super(1, new NeighborResidueArray(2, 3, NeighborResidueArray.Rule.UNEQUAL_DIAGONAL, 1), 1, 1, n -> new int[] {n, 4}, true);
  }
}
