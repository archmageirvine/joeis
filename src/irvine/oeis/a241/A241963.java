package irvine.oeis.a241;

import irvine.oeis.BoundedWindowSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A241963 Number of length n+3 0..7 arrays with no consecutive four elements summing to more than 2*7.
 * @author Gregory Morse
 */
public class A241963 extends ArraySelector {

  /** Construct the sequence. */
  public A241963() {
    super(1, new BoundedWindowSumArray(4, 2), 1, n -> new int[] {n, 7});
  }
}
