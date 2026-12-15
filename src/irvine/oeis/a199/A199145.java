package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199145
 * @author Gregory Morse
 */
public class A199145 extends ArraySelector {

  /** Construct the sequence. */
  public A199145() {
    super(1, new NeighborDegreeArray(4, Degree.ONE_OR_TWO, false, 1), 1, n -> new int[] {n, 4});
  }
}
