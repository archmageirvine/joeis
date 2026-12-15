package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199225
 * @author Gregory Morse
 */
public class A199225 extends ArraySelector {

  /** Construct the sequence. */
  public A199225() {
    super(1, new NeighborDegreeArray(3, Degree.AT_MOST_ONE, false, 1, true), 1, n -> new int[] {n, 3});
  }
}
