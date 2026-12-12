package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251786
 * @author Gregory Morse
 */
public class A251786 extends ArraySelector {

  /** Construct the sequence. */
  public A251786() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0x333, 0x333, 0x333, 0x333), 3, 3, n -> new int[] {n + 2, 5}, true);
  }
}
