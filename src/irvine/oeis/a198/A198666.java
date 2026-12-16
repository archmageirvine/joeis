package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198666 Number of nX5 0..4 arrays with values 0..4 introduced in row major order and each element equal to one or two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198666 extends ArraySelector {

  /** Construct the sequence. */
  public A198666() {
    super(1, new NeighborDegreeArray(5, Degree.ONE_OR_TWO, false, 1), 1, n -> new int[] {n, 5});
  }
}
