package irvine.oeis.a350;

import irvine.oeis.transform.NonzeroHankelSequence;

/**
 * A350350 Lexicographically earliest nondecreasing sequence of positive integers such that the Hankel matrix of any odd number of consecutive terms is invertible.
 * @author Gregory Morse
 */
public class A350350 extends NonzeroHankelSequence {

  /** Construct the sequence. */
  public A350350() {
    super(Mode.NONDECREASING);
  }
}
