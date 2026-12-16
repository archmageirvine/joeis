package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199251 Number of nX3 0..3 arrays with values 0..3 introduced in row major order, the number of instances of each value within one of each other, and no element equal to any horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A199251 extends ArraySelector {

  /** Construct the sequence. */
  public A199251() {
    super(1, new NeighborDegreeArray(4, Degree.ZERO, false, 1, true), 1, n -> new int[] {n, 3});
  }
}
