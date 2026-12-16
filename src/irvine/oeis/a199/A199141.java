package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199141 Number of n X n 0..3 arrays with values 0..3 introduced in row major order and each element equal to one or two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A199141 extends ArraySelector {

  /** Construct the sequence. */
  public A199141() {
    super(1, new NeighborDegreeArray(4, Degree.ONE_OR_TWO, false, 1), 1, n -> new int[] {n, n});
  }
}
