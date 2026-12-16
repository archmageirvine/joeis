package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198624 Number of nX5 0..5 arrays with values 0..5 introduced in row major order and each element equal to at least one horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A198624 extends ArraySelector {

  /** Construct the sequence. */
  public A198624() {
    super(1, new NeighborDegreeArray(6, Degree.POSITIVE, false, 1), 1, n -> new int[] {n, 5});
  }
}
