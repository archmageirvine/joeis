package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251831
 * @author Gregory Morse
 */
public class A251831 extends ArraySelector {

  /** Construct the sequence. */
  public A251831() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0x387, 0x387, 0x387, 0x387), 3, 3, n -> new int[] {n + 2, 4}, true);
  }
}
