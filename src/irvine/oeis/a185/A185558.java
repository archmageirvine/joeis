package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185558 1/3 the number of nX8 0..2 arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A185558 extends ArraySelector {

  /** Construct the sequence. */
  public A185558() {
    super(1, new FixedColorNeighborArray(3), 1, n -> new int[] {n, 8});
  }
}
