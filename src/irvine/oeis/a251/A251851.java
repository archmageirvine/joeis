package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251851
 * @author Gregory Morse
 */
public class A251851 extends ArraySelector {

  /** Construct the sequence. */
  public A251851() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0xac, 0xac, 0xac, 0xac), 3, 3, n -> new int[] {n + 2, 8}, true);
  }
}
