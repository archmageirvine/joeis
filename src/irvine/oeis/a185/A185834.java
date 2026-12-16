package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185834 Half the number of nX8 binary arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A185834 extends ArraySelector {

  /** Construct the sequence. */
  public A185834() {
    super(1, new FixedColorNeighborArray(2), 1, n -> new int[] {n, 8});
  }
}
