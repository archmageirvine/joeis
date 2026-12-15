package irvine.oeis.a239;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A239984
 * @author Gregory Morse
 */
public class A239984 extends ArraySelector {

  /** Construct the sequence. */
  public A239984() {
    super(1, new ResiduePrefixSumStrip(4, 0, 2, 1), 1, n -> new int[] {n, 6});
  }
}
