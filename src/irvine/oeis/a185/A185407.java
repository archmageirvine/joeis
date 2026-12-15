package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185407
 * @author Gregory Morse
 */
public class A185407 extends ArraySelector {

  /** Construct the sequence. */
  public A185407() {
    super(1, new FixedColorNeighborArray(7), 1, n -> new int[] {n, 4});
  }
}
