package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198524 Number of nX4 0..4 arrays with values 0..4 introduced in row major order and each element equal to no more than two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198524 extends ArraySelector {

  /** Construct the sequence. */
  public A198524() {
    super(1, new NeighborDegreeArray(5, Degree.AT_MOST_TWO, false, 1), 1, n -> new int[] {n, 4});
  }
}
