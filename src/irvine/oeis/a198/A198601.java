package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198601 Number of 2nX10 0..3 arrays with values 0..3 introduced in row major order and each element equal to exactly two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198601 extends ArraySelector {

  /** Construct the sequence. */
  public A198601() {
    super(1, new NeighborDegreeArray(4, Degree.TWO, false, 2), 1, n -> new int[] {n, 5});
  }
}
