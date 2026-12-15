package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198595
 * @author Gregory Morse
 */
public class A198595 extends ArraySelector {

  /** Construct the sequence. */
  public A198595() {
    super(1, new NeighborDegreeArray(4, Degree.ODD, false, 2), 1, n -> new int[] {n, 3});
  }
}
