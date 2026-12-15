package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199584
 * @author Gregory Morse
 */
public class A199584 extends ArraySelector {

  /** Construct the sequence. */
  public A199584() {
    super(1, new NeighborDegreeArray(4, Degree.POSITIVE, false, 1, true), 1, n -> new int[] {n, 2});
  }
}
