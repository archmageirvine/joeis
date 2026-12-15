package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198651
 * @author Gregory Morse
 */
public class A198651 extends ArraySelector {

  /** Construct the sequence. */
  public A198651() {
    super(1, new NeighborDegreeArray(7, Degree.POSITIVE, false, 1), 1, n -> new int[] {n, 4});
  }
}
