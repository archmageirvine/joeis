package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198450 Number of 2nX8 0..2 arrays with values 0..2 introduced in row major order and each element unequal to exactly two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198450 extends ArraySelector {

  /** Construct the sequence. */
  public A198450() {
    super(1, new NeighborDegreeArray(3, Degree.TWO, true, 2), 1, n -> new int[] {n, 4});
  }
}
