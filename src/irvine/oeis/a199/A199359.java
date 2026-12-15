package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199359
 * @author Gregory Morse
 */
public class A199359 extends ArraySelector {

  /** Construct the sequence. */
  public A199359() {
    super(1, new NeighborDegreeArray(4, Degree.ONE_OR_TWO, false, 1, true), 1, n -> new int[] {n, 2});
  }
}
