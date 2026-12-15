package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198701
 * @author Gregory Morse
 */
public class A198701 extends ArraySelector {

  /** Construct the sequence. */
  public A198701() {
    super(1, new NeighborDegreeArray(5, Degree.POSITIVE, false, 1), 1, n -> new int[] {n, n});
  }
}
