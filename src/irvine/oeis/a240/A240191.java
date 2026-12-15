package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240191
 * @author Gregory Morse
 */
public class A240191 extends ArraySelector {

  /** Construct the sequence. */
  public A240191() {
    super(1, new ResiduePrefixSumStrip(4, 0, 1, 3), 1, n -> new int[] {n, 6});
  }
}
