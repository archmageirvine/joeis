package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185537 1/6 the number of nX4 0..5 arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A185537 extends ArraySelector {

  /** Construct the sequence. */
  public A185537() {
    super(1, new FixedColorNeighborArray(6), 1, n -> new int[] {n, 4});
  }
}
