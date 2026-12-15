package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240405
 * @author Gregory Morse
 */
public class A240405 extends ArraySelector {

  /** Construct the sequence. */
  public A240405() {
    super(1, new ResiduePrefixSumStrip(4, 1, 3, 0), 1, n -> new int[] {n, 6});
  }
}
