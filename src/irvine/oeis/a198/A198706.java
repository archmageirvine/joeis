package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198706 Number of nX6 0..4 arrays with values 0..4 introduced in row major order and each element equal to at least one horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A198706 extends ArraySelector {

  /** Construct the sequence. */
  public A198706() {
    super(1, new NeighborDegreeArray(5, Degree.POSITIVE, false, 1), 1, n -> new int[] {n, 6});
  }
}
