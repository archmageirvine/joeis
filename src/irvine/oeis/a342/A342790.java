package irvine.oeis.a342;

import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342790 Positions of palindromes in A342753.
 * @author Gregory Morse
 */
public class A342790 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342790() {
    super(A342753.words(), Condition.PALINDROME);
  }
}
