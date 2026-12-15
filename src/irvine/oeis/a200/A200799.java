package irvine.oeis.a200;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200799
 * @author Gregory Morse
 */
public class A200799 extends ArraySelector {

  /** Construct the sequence. */
  public A200799() {
    super(1, new NeighborDegreeArray(4, Degree.AT_MOST_TWO, false, 1), 1, n -> new int[] {n, 6});
  }
}
