package irvine.oeis.a241;

import irvine.oeis.BoundedWindowSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A241935 Number of length n+4 0..7 arrays with no consecutive five elements summing to more than 2*7.
 * @author Gregory Morse
 */
public class A241935 extends ArraySelector {

  /** Construct the sequence. */
  public A241935() {
    super(1, new BoundedWindowSumArray(5, 2), 1, n -> new int[] {n, 7});
  }
}
