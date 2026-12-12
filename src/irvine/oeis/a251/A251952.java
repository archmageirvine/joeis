package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251952
 * @author Gregory Morse
 */
public class A251952 extends ArraySelector {

  /** Construct the sequence. */
  public A251952() {
    super(1, new LocalLineSumArray(1, 3, 3, 3, 0x77, 0x77, 0x77, 0x77), 3, 3, n -> new int[] {n + 2, 4}, true);
  }
}
