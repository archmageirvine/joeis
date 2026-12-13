package irvine.oeis.a202;

import irvine.oeis.ShortCircularZeroProductWords;

/**
 * A202008 Number of -n..n circular arrays x(0..5) of 6 elements with zero sums of x(i) and x(i)*x((i+1) mod 6).
 * @author Gregory Morse
 */
public class A202008 extends ShortCircularZeroProductWords {

  /** Construct the sequence. */
  public A202008() {
    super(6);
  }
}
