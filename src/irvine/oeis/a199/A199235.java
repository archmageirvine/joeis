package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199235 Number of nX6 0..2 arrays with values 0..2 introduced in row major order, the number of instances of each value within one of each other, and every element equal to at least one horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A199235 extends ArraySelector {

  /** Construct the sequence. */
  public A199235() {
    super(1, new NeighborDegreeArray(3, Degree.POSITIVE, false, 1, true), 1, n -> new int[] {n, 6});
  }
}
