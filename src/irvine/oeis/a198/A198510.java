package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198510 Number of 2n X 6 0..4 arrays with values 0..4 introduced in row major order and each element unequal to exactly two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198510 extends ArraySelector {

  /** Construct the sequence. */
  public A198510() {
    super(1, new NeighborDegreeArray(5, Degree.TWO, true, 2), 1, n -> new int[] {n, 3});
  }
}
