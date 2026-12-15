package irvine.oeis.a241;

import irvine.oeis.BoundedWindowSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A241960
 * @author Gregory Morse
 */
public class A241960 extends ArraySelector {

  /** Construct the sequence. */
  public A241960() {
    super(1, new BoundedWindowSumArray(4, 2), 1, n -> new int[] {n, 4});
  }
}
