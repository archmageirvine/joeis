package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A185901
 * @author Gregory Morse
 */
public class A185901 extends ArraySelector {

  /** Construct the sequence. */
  public A185901() {
    super(1, new FixedColorNeighborArray(8), 1, n -> new int[] {n, 4});
  }
}
