package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185824 1/5 the number of nX8 0..4 arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A185824 extends ArraySelector {

  /** Construct the sequence. */
  public A185824() {
    super(1, new FixedColorNeighborArray(5), 1, n -> new int[] {n, 8});
  }
}
