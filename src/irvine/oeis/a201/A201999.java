package irvine.oeis.a201;

import irvine.oeis.CircularZeroProductWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201999 Number of -1..1 circular arrays x(0..n+1) of n+2 elements with zero sums of x(i) and x(i)*x((i+1) mod (n+2)).
 * @author Gregory Morse
 */
public class A201999 extends ArraySelector {

  /** Construct the sequence. */
  public A201999() {
    super(1, new CircularZeroProductWords(), 1, n -> new int[] {n, 1});
  }
}
