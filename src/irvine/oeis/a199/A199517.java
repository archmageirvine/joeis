package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199517 Number of nX2 0..3 arrays with values 0..3 introduced in row major order, the number of instances of each value within one of each other, and every element equal to two or fewer horizontal or vertical neighbors.
 * @author Gregory Morse
 */
public class A199517 extends ArraySelector {

  /** Construct the sequence. */
  public A199517() {
    super(1, new NeighborDegreeArray(4, Degree.AT_MOST_TWO, false, 1, true), 1, n -> new int[] {n, 2});
  }
}
