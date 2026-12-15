package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;
import irvine.oeis.NeighborDegreeArray.Degree;
import irvine.oeis.triangle.ArraySelector;

/**
 * A198667
 * @author Gregory Morse
 */
public class A198667 extends ArraySelector {

  /** Construct the sequence. */
  public A198667() {
    super(1, new NeighborDegreeArray(5, Degree.ONE_OR_TWO, false, 1), 1, n -> new int[] {n, 6});
  }
}
