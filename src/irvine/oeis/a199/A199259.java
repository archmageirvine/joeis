package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199259
 * @author Gregory Morse
 */
public class A199259 extends ArraySelector {

  /** Construct the sequence. */
  public A199259() {
    super(1, new NeighborDegreeArray(3, Degree.ONE, false, 1, true), 1, n -> new int[] {2 * n, 3});
  }
}
