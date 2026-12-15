package irvine.oeis.a241;

import irvine.oeis.BoundedWindowSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A241618
 * @author Gregory Morse
 */
public class A241618 extends ArraySelector {

  /** Construct the sequence. */
  public A241618() {
    super(1, new BoundedWindowSumArray(3, 1), 1, n -> new int[] {n, 12});
  }
}
