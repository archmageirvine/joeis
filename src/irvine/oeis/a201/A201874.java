package irvine.oeis.a201;

import irvine.oeis.ShortBoundedDifferenceWords;

/**
 * A201874 Number of zero-sum -n..n arrays of 3 elements with first and second differences also in -n..n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A201874 extends ShortBoundedDifferenceWords {

  /** Construct the sequence. */
  public A201874() {
    super(3, 2);
  }
}
