package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185407 1/7 the number of nX4 0..6 arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A185407 extends ArraySelector {

  /** Construct the sequence. */
  public A185407() {
    super(1, new FixedColorNeighborArray(7), 1, n -> new int[] {n, 4});
  }
}
