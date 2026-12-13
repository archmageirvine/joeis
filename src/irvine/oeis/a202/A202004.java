package irvine.oeis.a202;

import irvine.oeis.CircularZeroProductWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202004 Number of -6..6 circular arrays x(0..n+1) of n+2 elements with zero sums of x(i) and x(i)*x((i+1) mod (n+2)).
 * @author Gregory Morse
 */
public class A202004 extends ArraySelector {

  /** Construct the sequence. */
  public A202004() {
    super(1, new CircularZeroProductWords(), 1, n -> new int[] {n, 6});
  }
}
