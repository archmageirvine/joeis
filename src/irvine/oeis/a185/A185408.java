package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185408 1/7 the number of n X 5 0..6 arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A185408 extends ArraySelector {

  /** Construct the sequence. */
  public A185408() {
    super(1, new FixedColorNeighborArray(7), 1, n -> new int[] {n, 5});
  }
}
