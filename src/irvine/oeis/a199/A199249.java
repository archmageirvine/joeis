package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A199249
 * @author Gregory Morse
 */
public class A199249 extends ArraySelector {

  /** Construct the sequence. */
  public A199249() {
    super(1, new NeighborDegreeArray(4, Degree.ZERO, false, 1, true), 1, n -> new int[] {n, n});
  }
}
