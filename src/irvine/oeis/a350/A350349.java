package irvine.oeis.a350;

import irvine.oeis.transform.NonzeroHankelSequence;

/**
 * A350349 Lexicographically earliest increasing sequence of positive integers such that the Hankel matrix of any odd number of consecutive terms is invertible.
 * @author Gregory Morse
 */
public class A350349 extends NonzeroHankelSequence {

  /** Construct the sequence. */
  public A350349() {
    super(Mode.INCREASING);
  }
}
