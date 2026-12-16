package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199100 Number of nX7 0..2 arrays with values 0..2 introduced in row major order, the number of instances of each value within one of each other, and every element equal to two or fewer horizontal or vertical neighbors.
 * @author Gregory Morse
 */
public class A199100 extends ArraySelector {

  /** Construct the sequence. */
  public A199100() {
    super(1, new NeighborDegreeArray(3, Degree.AT_MOST_TWO, false, 1, true), 1, n -> new int[] {n, 7});
  }
}
