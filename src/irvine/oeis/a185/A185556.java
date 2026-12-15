package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185556
 * @author Gregory Morse
 */
public class A185556 extends ArraySelector {

  /** Construct the sequence. */
  public A185556() {
    super(1, new FixedColorNeighborArray(3), 1, n -> new int[] {n, 6});
  }
}
