package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185831 Half the number of nX5 binary arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A185831 extends ArraySelector {

  /** Construct the sequence. */
  public A185831() {
    super(1, new FixedColorNeighborArray(2), 1, n -> new int[] {n, 5});
  }
}
