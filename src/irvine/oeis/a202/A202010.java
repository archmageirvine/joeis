package irvine.oeis.a202;

import irvine.oeis.ShortCircularZeroProductWords;

/**
 * A202010 Number of -n..n circular arrays x(0..7) of 8 elements with zero sums of x(i) and x(i)*x((i+1) mod 8).
 * @author Gregory Morse
 */
public class A202010 extends ShortCircularZeroProductWords {

  /** Construct the sequence. */
  public A202010() {
    super(8);
  }
}
