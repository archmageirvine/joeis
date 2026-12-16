package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199654 Number of nX7 0..2 arrays with values 0..2 introduced in row major order and each element equal to no more than two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A199654 extends ArraySelector {

  /** Construct the sequence. */
  public A199654() {
    super(1, new NeighborDegreeArray(3, Degree.AT_MOST_TWO, false, 1), 1, n -> new int[] {n, 7});
  }
}
