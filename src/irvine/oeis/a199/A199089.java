package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199089
 * @author Gregory Morse
 */
public class A199089 extends ArraySelector {

  /** Construct the sequence. */
  public A199089() {
    super(1, new NeighborDegreeArray(4, Degree.ONE, false, 1, true), 1, n -> new int[] {4 * n, 2});
  }
}
