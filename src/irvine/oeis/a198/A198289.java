package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198289
 * @author Gregory Morse
 */
public class A198289 extends ArraySelector {

  /** Construct the sequence. */
  public A198289() {
    super(1, new NeighborDegreeArray(4, Degree.ONE, false, 2), 1, n -> new int[] {n, 3});
  }
}
