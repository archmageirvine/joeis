package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183538 Number of nX4 0..3 arrays with each element equal to either the sum mod 4 of its horizontal and vertical neighbors or the sum mod 4 of its diagonal and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A183538 extends ArraySelector {

  /** Construct the sequence. */
  public A183538() {
    super(1, new NeighborResidueArray(4, 4, NeighborResidueArray.Rule.EQUAL_CROSS_OR_DIAGONAL, 1), 1, 1, n -> new int[] {n, 4}, true);
  }
}
