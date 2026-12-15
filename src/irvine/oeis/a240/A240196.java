package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240196
 * @author Gregory Morse
 */
public class A240196 extends ArraySelector {

  /** Construct the sequence. */
  public A240196() {
    super(1, new ResiduePrefixSumStrip(4, 0, 1, 3), 1, n -> new int[] {6, n});
  }
}
