package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198640 Number of 2nX6 0..2 arrays with values 0..2 introduced in row major order and each element equal to an even number of horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198640 extends ArraySelector {

  /** Construct the sequence. */
  public A198640() {
    super(1, new NeighborDegreeArray(3, Degree.EVEN, false, 2), 1, n -> new int[] {n, 3});
  }
}
