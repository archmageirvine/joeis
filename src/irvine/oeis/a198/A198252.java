package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198252
 * @author Gregory Morse
 */
public class A198252 extends ArraySelector {

  /** Construct the sequence. */
  public A198252() {
    super(1, new NeighborDegreeArray(5, Degree.TWO, false, 2), 1, n -> new int[] {n, 7});
  }
}
