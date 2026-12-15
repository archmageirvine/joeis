package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198208
 * @author Gregory Morse
 */
public class A198208 extends ArraySelector {

  /** Construct the sequence. */
  public A198208() {
    super(1, new NeighborDegreeArray(4, Degree.TWO, true, 2), 1, n -> new int[] {n, 4});
  }
}
