package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198537
 * @author Gregory Morse
 */
public class A198537 extends ArraySelector {

  /** Construct the sequence. */
  public A198537() {
    super(1, new NeighborDegreeArray(5, Degree.EVEN, false, 2), 1, n -> new int[] {n, 3});
  }
}
