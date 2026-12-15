package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198278
 * @author Gregory Morse
 */
public class A198278 extends ArraySelector {

  /** Construct the sequence. */
  public A198278() {
    super(1, new NeighborDegreeArray(3, Degree.TWO, false, 2), 1, n -> new int[] {n, n});
  }
}
