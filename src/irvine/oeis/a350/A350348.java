package irvine.oeis.a350;

import irvine.oeis.transform.NonzeroHankelSequence;

/**
 * A350348 Lexicographically earliest sequence of distinct positive integers such that the Hankel matrix of any odd number of consecutive terms is invertible.
 * @author Gregory Morse
 */
public class A350348 extends NonzeroHankelSequence {

  /** Construct the sequence. */
  public A350348() {
    super(Mode.DISTINCT);
  }
}
