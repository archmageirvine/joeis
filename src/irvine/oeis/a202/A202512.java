package irvine.oeis.a202;

import irvine.oeis.ShortBoundedDifferenceWords;

/**
 * A202512 Number of zero-sum -n..n arrays of 4 elements with first through third differences also in -n..n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A202512 extends ShortBoundedDifferenceWords {

  /** Construct the sequence. */
  public A202512() {
    super(4, 3);
  }
}
