package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198531
 * @author Gregory Morse
 */
public class A198531 extends ArraySelector {

  /** Construct the sequence. */
  public A198531() {
    super(1, new NeighborDegreeArray(3, Degree.ONE, false, 2), 1, n -> new int[] {n, 4});
  }
}
