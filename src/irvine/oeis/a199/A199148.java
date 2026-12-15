package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199148
 * @author Gregory Morse
 */
public class A199148 extends ArraySelector {

  /** Construct the sequence. */
  public A199148() {
    super(1, new NeighborDegreeArray(4, Degree.ONE_OR_TWO, false, 1), 1, n -> new int[] {n, 7});
  }
}
