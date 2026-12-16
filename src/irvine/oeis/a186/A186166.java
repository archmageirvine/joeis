package irvine.oeis.a186;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A186166 1/4 the number of n X 7 0..3 arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A186166 extends ArraySelector {

  /** Construct the sequence. */
  public A186166() {
    super(1, new FixedColorNeighborArray(4), 1, n -> new int[] {n, 7});
  }
}
