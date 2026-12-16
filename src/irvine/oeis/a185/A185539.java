package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185539 1/6 the number of nX6 0..5 arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A185539 extends ArraySelector {

  /** Construct the sequence. */
  public A185539() {
    super(1, new FixedColorNeighborArray(6), 1, n -> new int[] {n, 6});
  }
}
