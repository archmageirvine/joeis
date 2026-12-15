package irvine.oeis.a186;

import irvine.oeis.FixedColorNeighborArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A186163
 * @author Gregory Morse
 */
public class A186163 extends ArraySelector {

  /** Construct the sequence. */
  public A186163() {
    super(1, new FixedColorNeighborArray(4), 1, n -> new int[] {n, 4});
  }
}
