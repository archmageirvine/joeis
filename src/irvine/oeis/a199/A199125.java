package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199125 Number of n X n 0..2 arrays with values 0..2 introduced in row major order, the number of instances of each value within one of each other, and no element equal to any horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A199125 extends ArraySelector {

  /** Construct the sequence. */
  public A199125() {
    super(1, new NeighborDegreeArray(3, Degree.ZERO, false, 1, true), 1, n -> new int[] {n, n});
  }
}
