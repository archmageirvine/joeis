package irvine.oeis.a241;

import irvine.oeis.BoundedWindowSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A241617 Number of length n+2 0..11 arrays with no consecutive three elements summing to more than 11.
 * @author Gregory Morse
 */
public class A241617 extends ArraySelector {

  /** Construct the sequence. */
  public A241617() {
    super(1, new BoundedWindowSumArray(3, 1), 1, n -> new int[] {n, 11});
  }
}
