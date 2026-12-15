package irvine.oeis.a186;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A186167
 * @author Gregory Morse
 */
public class A186167 extends ArraySelector {

  /** Construct the sequence. */
  public A186167() {
    super(1, new FixedColorNeighborArray(4), 1, n -> new int[] {n, 8});
  }
}
