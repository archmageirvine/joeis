package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199131
 * @author Gregory Morse
 */
public class A199131 extends ArraySelector {

  /** Construct the sequence. */
  public A199131() {
    super(1, new NeighborDegreeArray(3, Degree.ZERO, false, 1, true), 1, n -> new int[] {n, 6});
  }
}
