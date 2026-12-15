package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199643
 * @author Gregory Morse
 */
public class A199643 extends ArraySelector {

  /** Construct the sequence. */
  public A199643() {
    super(1, new NeighborDegreeArray(3, Degree.ONE_OR_TWO, false, 1), 1, n -> new int[] {n, 4});
  }
}
