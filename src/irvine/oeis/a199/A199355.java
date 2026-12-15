package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199355
 * @author Gregory Morse
 */
public class A199355 extends ArraySelector {

  /** Construct the sequence. */
  public A199355() {
    super(1, new NeighborDegreeArray(4, Degree.AT_MOST_ONE, false, 1, true), 1, n -> new int[] {n, 6});
  }
}
