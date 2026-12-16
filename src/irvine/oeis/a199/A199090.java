package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199090 Number of 2nX4 0..3 arrays with values 0..3 introduced in row major order, the number of instances of each value within one of each other, and every element equal to exactly one horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A199090 extends ArraySelector {

  /** Construct the sequence. */
  public A199090() {
    super(1, new NeighborDegreeArray(4, Degree.ONE, false, 1, true), 1, n -> new int[] {2 * n, 4});
  }
}
