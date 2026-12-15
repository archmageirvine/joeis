package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185822
 * @author Gregory Morse
 */
public class A185822 extends ArraySelector {

  /** Construct the sequence. */
  public A185822() {
    super(1, new FixedColorNeighborArray(5), 1, n -> new int[] {n, 6});
  }
}
