package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185555 1/3 the number of nX5 0..2 arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A185555 extends ArraySelector {

  /** Construct the sequence. */
  public A185555() {
    super(1, new FixedColorNeighborArray(3), 1, n -> new int[] {n, 5});
  }
}
