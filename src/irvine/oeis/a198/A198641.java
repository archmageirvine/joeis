package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198641
 * @author Gregory Morse
 */
public class A198641 extends ArraySelector {

  /** Construct the sequence. */
  public A198641() {
    super(1, new NeighborDegreeArray(3, Degree.EVEN, false, 2), 1, n -> new int[] {n, 4});
  }
}
