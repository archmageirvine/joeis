package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185537
 * @author Gregory Morse
 */
public class A185537 extends ArraySelector {

  /** Construct the sequence. */
  public A185537() {
    super(1, new FixedColorNeighborArray(6), 1, n -> new int[] {n, 4});
  }
}
