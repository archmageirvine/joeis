package irvine.oeis.a186;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A186165 1/4 the number of nX6 0..3 arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A186165 extends ArraySelector {

  /** Construct the sequence. */
  public A186165() {
    super(1, new FixedColorNeighborArray(4), 1, n -> new int[] {n, 6});
  }
}
