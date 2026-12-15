package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199125
 * @author Gregory Morse
 */
public class A199125 extends ArraySelector {

  /** Construct the sequence. */
  public A199125() {
    super(1, new NeighborDegreeArray(3, Degree.ZERO, false, 1, true), 1, n -> new int[] {n, n});
  }
}
