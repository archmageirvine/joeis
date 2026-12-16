package irvine.oeis.a242;

import irvine.oeis.BoundedWindowSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A242143 Number of length n+5 0..7 arrays with no consecutive six elements summing to more than 3*7.
 * @author Gregory Morse
 */
public class A242143 extends ArraySelector {

  /** Construct the sequence. */
  public A242143() {
    super(1, new BoundedWindowSumArray(6, 3), 1, n -> new int[] {n, 7});
  }
}
