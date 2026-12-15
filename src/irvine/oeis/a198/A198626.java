package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198626
 * @author Gregory Morse
 */
public class A198626 extends ArraySelector {

  /** Construct the sequence. */
  public A198626() {
    super(1, new NeighborDegreeArray(6, Degree.POSITIVE, false, 1), 1, n -> new int[] {n, 7});
  }
}
