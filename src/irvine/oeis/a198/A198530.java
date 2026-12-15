package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198530
 * @author Gregory Morse
 */
public class A198530 extends ArraySelector {

  /** Construct the sequence. */
  public A198530() {
    super(1, new NeighborDegreeArray(3, Degree.ONE, false, 2), 1, n -> new int[] {n, 3});
  }
}
