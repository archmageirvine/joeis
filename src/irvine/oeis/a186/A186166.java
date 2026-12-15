package irvine.oeis.a186;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A186166
 * @author Gregory Morse
 */
public class A186166 extends ArraySelector {

  /** Construct the sequence. */
  public A186166() {
    super(1, new FixedColorNeighborArray(4), 1, n -> new int[] {n, 7});
  }
}
