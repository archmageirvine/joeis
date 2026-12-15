package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198597
 * @author Gregory Morse
 */
public class A198597 extends ArraySelector {

  /** Construct the sequence. */
  public A198597() {
    super(1, new NeighborDegreeArray(4, Degree.TWO, false, 2), 1, n -> new int[] {n, n});
  }
}
