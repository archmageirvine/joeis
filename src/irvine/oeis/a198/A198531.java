package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198531 Number of 2nX8 0..2 arrays with values 0..2 introduced in row major order and each element equal to exactly one horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A198531 extends ArraySelector {

  /** Construct the sequence. */
  public A198531() {
    super(1, new NeighborDegreeArray(3, Degree.ONE, false, 2), 1, n -> new int[] {n, 4});
  }
}
