package irvine.oeis.a202;

import irvine.oeis.ShortCircularZeroProductWords;

/**
 * A202009 Number of -n..n circular arrays x(0..6) of 7 elements with zero sums of x(i) and x(i)*x((i+1) mod 7).
 * @author Gregory Morse
 */
public class A202009 extends ShortCircularZeroProductWords {

  /** Construct the sequence. */
  public A202009() {
    super(7);
  }
}
