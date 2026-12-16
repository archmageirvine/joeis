package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198251 Number of 2nX12 0..4 arrays with values 0..4 introduced in row major order and each element equal to exactly two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198251 extends ArraySelector {

  /** Construct the sequence. */
  public A198251() {
    super(1, new NeighborDegreeArray(5, Degree.TWO, false, 2), 1, n -> new int[] {n, 6});
  }
}
