package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185554 1/3 the number of n X 4 0..2 arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A185554 extends ArraySelector {

  /** Construct the sequence. */
  public A185554() {
    super(1, new FixedColorNeighborArray(3), 1, n -> new int[] {n, 4});
  }
}
