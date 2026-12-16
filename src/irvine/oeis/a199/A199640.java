package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199640 Number of n X n 0..2 arrays with values 0..2 introduced in row major order and each element equal to one or two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A199640 extends ArraySelector {

  /** Construct the sequence. */
  public A199640() {
    super(1, new NeighborDegreeArray(3, Degree.ONE_OR_TWO, false, 1), 1, n -> new int[] {n, n});
  }
}
