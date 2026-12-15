package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185832
 * @author Gregory Morse
 */
public class A185832 extends ArraySelector {

  /** Construct the sequence. */
  public A185832() {
    super(1, new FixedColorNeighborArray(2), 1, n -> new int[] {n, 6});
  }
}
