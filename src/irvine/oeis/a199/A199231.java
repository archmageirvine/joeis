package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199231
 * @author Gregory Morse
 */
public class A199231 extends ArraySelector {

  /** Construct the sequence. */
  public A199231() {
    super(1, new NeighborDegreeArray(3, Degree.POSITIVE, false, 1, true), 1, n -> new int[] {n, 2});
  }
}
