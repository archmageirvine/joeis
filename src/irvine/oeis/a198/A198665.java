package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198665
 * @author Gregory Morse
 */
public class A198665 extends ArraySelector {

  /** Construct the sequence. */
  public A198665() {
    super(1, new NeighborDegreeArray(5, Degree.ONE_OR_TWO, false, 1), 1, n -> new int[] {n, 4});
  }
}
