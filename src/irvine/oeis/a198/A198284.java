package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198284
 * @author Gregory Morse
 */
public class A198284 extends ArraySelector {

  /** Construct the sequence. */
  public A198284() {
    super(1, new NeighborDegreeArray(3, Degree.TWO, false, 2), 1, n -> new int[] {n, 7});
  }
}
