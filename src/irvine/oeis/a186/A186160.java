package irvine.oeis.a186;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A186160
 * @author Gregory Morse
 */
public class A186160 extends ArraySelector {

  /** Construct the sequence. */
  public A186160() {
    super(1, new FixedColorNeighborArray(4), 1, n -> new int[] {n, n});
  }
}
