package irvine.oeis.a241;

import irvine.oeis.BoundedWindowSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A241934
 * @author Gregory Morse
 */
public class A241934 extends ArraySelector {

  /** Construct the sequence. */
  public A241934() {
    super(1, new BoundedWindowSumArray(5, 2), 1, n -> new int[] {n, 6});
  }
}
