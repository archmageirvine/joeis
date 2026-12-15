package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198668
 * @author Gregory Morse
 */
public class A198668 extends ArraySelector {

  /** Construct the sequence. */
  public A198668() {
    super(1, new NeighborDegreeArray(5, Degree.ONE_OR_TWO, false, 1), 1, n -> new int[] {n, 7});
  }
}
