package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240375
 * @author Gregory Morse
 */
public class A240375 extends ArraySelector {

  /** Construct the sequence. */
  public A240375() {
    super(1, new ResiduePrefixSumStrip(4, 1, 1, 0), 1, n -> new int[] {n, 6});
  }
}
