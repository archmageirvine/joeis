package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198660
 * @author Gregory Morse
 */
public class A198660 extends ArraySelector {

  /** Construct the sequence. */
  public A198660() {
    super(1, new NeighborDegreeArray(8, Degree.POSITIVE, false, 1), 1, n -> new int[] {n, 6});
  }
}
