package irvine.oeis.a206;

import irvine.oeis.a006.A006995;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A206924 Number of contiguous palindromic bit patterns in the n-th binary palindrome.
 * @author Gregory Morse
 */
public class A206924 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A206924() {
    super(1, new A006995(), A206925::count);
  }
}
