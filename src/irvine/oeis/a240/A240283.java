package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240283
 * @author Gregory Morse
 */
public class A240283 extends ArraySelector {

  /** Construct the sequence. */
  public A240283() {
    super(1, new ResiduePrefixSumStrip(4, 1, 2, 0), 1, n -> new int[] {n, 6});
  }
}
