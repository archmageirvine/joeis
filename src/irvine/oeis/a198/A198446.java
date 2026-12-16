package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198446 Number of 2nX2n 0..2 arrays with values 0..2 introduced in row major order and each element unequal to exactly two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198446 extends ArraySelector {

  /** Construct the sequence. */
  public A198446() {
    super(1, new NeighborDegreeArray(3, Degree.TWO, true, 2), 1, n -> new int[] {n, n});
  }
}
