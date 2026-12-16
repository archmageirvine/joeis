package irvine.oeis.a200;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200799 Number of n X 6 0..3 arrays with values 0..3 introduced in row major order and each element equal to no more than two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A200799 extends ArraySelector {

  /** Construct the sequence. */
  public A200799() {
    super(1, new NeighborDegreeArray(4, Degree.AT_MOST_TWO, false, 1), 1, n -> new int[] {n, 6});
  }
}
