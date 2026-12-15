package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198650
 * @author Gregory Morse
 */
public class A198650 extends ArraySelector {

  /** Construct the sequence. */
  public A198650() {
    super(1, new NeighborDegreeArray(7, Degree.POSITIVE, false, 1), 1, n -> new int[] {n, 3});
  }
}
