package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240346
 * @author Gregory Morse
 */
public class A240346 extends ArraySelector {

  /** Construct the sequence. */
  public A240346() {
    super(1, new ResiduePrefixSumStrip(4, 1, 1, 3), 1, n -> new int[] {n, 6});
  }
}
