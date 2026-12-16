package irvine.oeis.a241;

import irvine.oeis.BoundedWindowSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A241961 Number of length n+3 0..5 arrays with no consecutive four elements summing to more than 2*5.
 * @author Gregory Morse
 */
public class A241961 extends ArraySelector {

  /** Construct the sequence. */
  public A241961() {
    super(1, new BoundedWindowSumArray(4, 2), 1, n -> new int[] {n, 5});
  }
}
