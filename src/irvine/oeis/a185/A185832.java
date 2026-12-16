package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185832 Half the number of nX6 binary arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A185832 extends ArraySelector {

  /** Construct the sequence. */
  public A185832() {
    super(1, new FixedColorNeighborArray(2), 1, n -> new int[] {n, 6});
  }
}
