package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199090
 * @author Gregory Morse
 */
public class A199090 extends ArraySelector {

  /** Construct the sequence. */
  public A199090() {
    super(1, new NeighborDegreeArray(4, Degree.ONE, false, 1, true), 1, n -> new int[] {2 * n, 4});
  }
}
