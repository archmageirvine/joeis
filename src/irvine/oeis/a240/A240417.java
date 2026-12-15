package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240417
 * @author Gregory Morse
 */
public class A240417 extends ArraySelector {

  /** Construct the sequence. */
  public A240417() {
    super(1, new ResiduePrefixSumStrip(4, 0, 1, 0), 1, n -> new int[] {6, n});
  }
}
