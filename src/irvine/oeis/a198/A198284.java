package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198284 Number of 2n X 14 0..2 arrays with values 0..2 introduced in row major order and each element equal to exactly two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198284 extends ArraySelector {

  /** Construct the sequence. */
  public A198284() {
    super(1, new NeighborDegreeArray(3, Degree.TWO, false, 2), 1, n -> new int[] {n, 7});
  }
}
