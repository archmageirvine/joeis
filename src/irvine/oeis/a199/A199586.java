package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199586
 * @author Gregory Morse
 */
public class A199586 extends ArraySelector {

  /** Construct the sequence. */
  public A199586() {
    super(1, new NeighborDegreeArray(4, Degree.POSITIVE, false, 1, true), 1, n -> new int[] {n, 4});
  }
}
