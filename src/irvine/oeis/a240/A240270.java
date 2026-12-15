package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240270
 * @author Gregory Morse
 */
public class A240270 extends ArraySelector {

  /** Construct the sequence. */
  public A240270() {
    super(1, new ResiduePrefixSumStrip(4, 0, 1, 1), 1, n -> new int[] {n, 6});
  }
}
