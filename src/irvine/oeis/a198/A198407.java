package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198407 Number of 2nX6 0..4 arrays with values 0..4 introduced in row major order and each element equal to exactly one horizontal and vertical neighbor.
 * @author Gregory Morse
 */
public class A198407 extends ArraySelector {

  /** Construct the sequence. */
  public A198407() {
    super(1, new NeighborDegreeArray(5, Degree.ONE, false, 2), 1, n -> new int[] {n, 3});
  }
}
