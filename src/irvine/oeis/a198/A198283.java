package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198283
 * @author Gregory Morse
 */
public class A198283 extends ArraySelector {

  /** Construct the sequence. */
  public A198283() {
    super(1, new NeighborDegreeArray(3, Degree.TWO, false, 2), 1, n -> new int[] {n, 6});
  }
}
