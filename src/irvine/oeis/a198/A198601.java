package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198601
 * @author Gregory Morse
 */
public class A198601 extends ArraySelector {

  /** Construct the sequence. */
  public A198601() {
    super(1, new NeighborDegreeArray(4, Degree.TWO, false, 2), 1, n -> new int[] {n, 5});
  }
}
