package irvine.oeis.a242;

import irvine.oeis.BoundedWindowSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A242140 Number of length n+5 0..4 arrays with no consecutive six elements summing to more than 3*4.
 * @author Gregory Morse
 */
public class A242140 extends ArraySelector {

  /** Construct the sequence. */
  public A242140() {
    super(1, new BoundedWindowSumArray(6, 3), 1, n -> new int[] {n, 4});
  }
}
