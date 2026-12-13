package irvine.oeis.a201;

import irvine.oeis.ShortBoundedDifferenceWords;

/**
 * A201875 Number of zero-sum -n..n arrays of 4 elements with first and second differences also in -n..n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A201875 extends ShortBoundedDifferenceWords {

  /** Construct the sequence. */
  public A201875() {
    super(4, 2);
  }
}
