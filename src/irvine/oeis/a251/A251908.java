package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251908
 * @author Gregory Morse
 */
public class A251908 extends ArraySelector {

  /** Construct the sequence. */
  public A251908() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0x3cf, 0x3cf, 0x3cf, 0x3cf), 3, 3, n -> new int[] {n + 2, 5}, true);
  }
}
