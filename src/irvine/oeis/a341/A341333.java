package irvine.oeis.a341;

import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A341333 Positions of palindromes in the ordering of all 01-words defined at A341258.
 * @author Gregory Morse
 */
public class A341333 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A341333() {
    super(A341258.words(), Condition.PALINDROME);
  }
}
