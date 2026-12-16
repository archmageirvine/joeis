package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185538 1/6 the number of nX5 0..5 arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A185538 extends ArraySelector {

  /** Construct the sequence. */
  public A185538() {
    super(1, new FixedColorNeighborArray(6), 1, n -> new int[] {n, 5});
  }
}
