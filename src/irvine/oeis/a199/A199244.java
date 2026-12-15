package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199244
 * @author Gregory Morse
 */
public class A199244 extends ArraySelector {

  /** Construct the sequence. */
  public A199244() {
    super(1, new NeighborDegreeArray(3, Degree.ZERO_OR_TWO, false, 1, true), 1, n -> new int[] {n, 6});
  }
}
