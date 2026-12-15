package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199098
 * @author Gregory Morse
 */
public class A199098 extends ArraySelector {

  /** Construct the sequence. */
  public A199098() {
    super(1, new NeighborDegreeArray(3, Degree.AT_MOST_TWO, false, 1, true), 1, n -> new int[] {n, 5});
  }
}
