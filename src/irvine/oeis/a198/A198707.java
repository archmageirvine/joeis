package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198707
 * @author Gregory Morse
 */
public class A198707 extends ArraySelector {

  /** Construct the sequence. */
  public A198707() {
    super(1, new NeighborDegreeArray(5, Degree.POSITIVE, false, 1), 1, n -> new int[] {n, 7});
  }
}
