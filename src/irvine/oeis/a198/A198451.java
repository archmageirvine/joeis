package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198451
 * @author Gregory Morse
 */
public class A198451 extends ArraySelector {

  /** Construct the sequence. */
  public A198451() {
    super(1, new NeighborDegreeArray(3, Degree.TWO, true, 2), 1, n -> new int[] {n, 5});
  }
}
