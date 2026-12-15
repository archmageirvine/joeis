package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185902
 * @author Gregory Morse
 */
public class A185902 extends ArraySelector {

  /** Construct the sequence. */
  public A185902() {
    super(1, new FixedColorNeighborArray(8), 1, n -> new int[] {n, 5});
  }
}
