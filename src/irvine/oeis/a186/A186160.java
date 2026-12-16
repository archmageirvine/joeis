package irvine.oeis.a186;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A186160 1/4 the number of n X n 0..3 arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A186160 extends ArraySelector {

  /** Construct the sequence. */
  public A186160() {
    super(1, new FixedColorNeighborArray(4), 1, n -> new int[] {n, n});
  }
}
