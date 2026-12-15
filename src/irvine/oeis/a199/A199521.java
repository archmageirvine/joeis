package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199521
 * @author Gregory Morse
 */
public class A199521 extends ArraySelector {

  /** Construct the sequence. */
  public A199521() {
    super(1, new NeighborDegreeArray(4, Degree.AT_MOST_TWO, false, 1, true), 1, n -> new int[] {n, 6});
  }
}
