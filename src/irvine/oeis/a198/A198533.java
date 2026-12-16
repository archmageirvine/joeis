package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198533 Number of 2n X 4 0..4 arrays with values 0..4 introduced in row major order and each element equal to an odd number of horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198533 extends ArraySelector {

  /** Construct the sequence. */
  public A198533() {
    super(1, new NeighborDegreeArray(5, Degree.ODD, false, 2), 1, n -> new int[] {n, 2});
  }
}
