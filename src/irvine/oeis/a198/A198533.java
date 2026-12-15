package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198533
 * @author Gregory Morse
 */
public class A198533 extends ArraySelector {

  /** Construct the sequence. */
  public A198533() {
    super(1, new NeighborDegreeArray(5, Degree.ODD, false, 2), 1, n -> new int[] {n, 2});
  }
}
