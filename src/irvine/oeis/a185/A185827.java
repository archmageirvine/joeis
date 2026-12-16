package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185827 Half the number of n X n binary arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A185827 extends ArraySelector {

  /** Construct the sequence. */
  public A185827() {
    super(1, new FixedColorNeighborArray(2), 1, n -> new int[] {n, n});
  }
}
