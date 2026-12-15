package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198251
 * @author Gregory Morse
 */
public class A198251 extends ArraySelector {

  /** Construct the sequence. */
  public A198251() {
    super(1, new NeighborDegreeArray(5, Degree.TWO, false, 2), 1, n -> new int[] {n, 6});
  }
}
