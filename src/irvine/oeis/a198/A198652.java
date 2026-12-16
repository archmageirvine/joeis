package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198652 Number of n X 5 0..6 arrays with values 0..6 introduced in row major order and each element equal to at least one horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A198652 extends ArraySelector {

  /** Construct the sequence. */
  public A198652() {
    super(1, new NeighborDegreeArray(7, Degree.POSITIVE, false, 1), 1, n -> new int[] {n, 5});
  }
}
