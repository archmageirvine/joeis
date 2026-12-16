package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198278 Number of 2nX2n 0..2 arrays with values 0..2 introduced in row major order and each element equal to exactly two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198278 extends ArraySelector {

  /** Construct the sequence. */
  public A198278() {
    super(1, new NeighborDegreeArray(3, Degree.TWO, false, 2), 1, n -> new int[] {n, n});
  }
}
