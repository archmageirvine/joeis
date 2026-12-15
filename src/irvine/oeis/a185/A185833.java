package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185833
 * @author Gregory Morse
 */
public class A185833 extends ArraySelector {

  /** Construct the sequence. */
  public A185833() {
    super(1, new FixedColorNeighborArray(2), 1, n -> new int[] {n, 7});
  }
}
