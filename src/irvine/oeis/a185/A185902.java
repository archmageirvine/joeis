package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185902 1/8 the number of nX5 0..7 arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A185902 extends ArraySelector {

  /** Construct the sequence. */
  public A185902() {
    super(1, new FixedColorNeighborArray(8), 1, n -> new int[] {n, 5});
  }
}
