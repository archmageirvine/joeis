package irvine.oeis.a202;

import irvine.oeis.ShortCircularZeroProductWords;

/**
 * A202011 Number of -n..n circular arrays x(0..8) of 9 elements with zero sums of x(i) and x(i)*x((i+1) mod 9).
 * @author Gregory Morse
 */
public class A202011 extends ShortCircularZeroProductWords {

  /** Construct the sequence. */
  public A202011() {
    super(9);
  }
}
