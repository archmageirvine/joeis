package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198525
 * @author Gregory Morse
 */
public class A198525 extends ArraySelector {

  /** Construct the sequence. */
  public A198525() {
    super(1, new NeighborDegreeArray(5, Degree.AT_MOST_TWO, false, 1), 1, n -> new int[] {n, 5});
  }
}
