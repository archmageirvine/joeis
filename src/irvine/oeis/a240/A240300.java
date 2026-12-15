package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240300
 * @author Gregory Morse
 */
public class A240300 extends ArraySelector {

  /** Construct the sequence. */
  public A240300() {
    super(1, new ResiduePrefixSumStrip(4, 0, 2, 2), 1, n -> new int[] {6, n});
  }
}
