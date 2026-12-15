package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185539
 * @author Gregory Morse
 */
public class A185539 extends ArraySelector {

  /** Construct the sequence. */
  public A185539() {
    super(1, new FixedColorNeighborArray(6), 1, n -> new int[] {n, 6});
  }
}
