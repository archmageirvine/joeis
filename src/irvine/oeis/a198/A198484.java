package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198484
 * @author Gregory Morse
 */
public class A198484 extends ArraySelector {

  /** Construct the sequence. */
  public A198484() {
    super(1, new NeighborDegreeArray(4, Degree.EVEN, false, 2), 1, n -> new int[] {n, 3});
  }
}
