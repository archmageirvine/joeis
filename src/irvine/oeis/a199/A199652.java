package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199652
 * @author Gregory Morse
 */
public class A199652 extends ArraySelector {

  /** Construct the sequence. */
  public A199652() {
    super(1, new NeighborDegreeArray(3, Degree.AT_MOST_TWO, false, 1), 1, n -> new int[] {n, 5});
  }
}
