package irvine.oeis.a241;

import irvine.oeis.BoundedWindowSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A241932 Number of length n+4 0..4 arrays with no consecutive five elements summing to more than 2*4.
 * @author Gregory Morse
 */
public class A241932 extends ArraySelector {

  /** Construct the sequence. */
  public A241932() {
    super(1, new BoundedWindowSumArray(5, 2), 1, n -> new int[] {n, 4});
  }
}
