package irvine.oeis.a241;

import irvine.oeis.BoundedWindowSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A241933 Number of length n+4 0..5 arrays with no consecutive five elements summing to more than 2*5.
 * @author Gregory Morse
 */
public class A241933 extends ArraySelector {

  /** Construct the sequence. */
  public A241933() {
    super(1, new BoundedWindowSumArray(5, 2), 1, n -> new int[] {n, 5});
  }
}
