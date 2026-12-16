package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199089 Number of 4nX2 0..3 arrays with values 0..3 introduced in row major order, the number of instances of each value within one of each other, and every element equal to exactly one horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A199089 extends ArraySelector {

  /** Construct the sequence. */
  public A199089() {
    super(1, new NeighborDegreeArray(4, Degree.ONE, false, 1, true), 1, n -> new int[] {4 * n, 2});
  }
}
