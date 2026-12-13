package irvine.oeis.a202;

import irvine.oeis.CircularZeroProductWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202002 Number of -4..4 circular arrays x(0..n+1) of n+2 elements with zero sums of x(i) and x(i)*x((i+1) mod (n+2)).
 * @author Gregory Morse
 */
public class A202002 extends ArraySelector {

  /** Construct the sequence. */
  public A202002() {
    super(1, new CircularZeroProductWords(), 1, n -> new int[] {n, 4});
  }
}
