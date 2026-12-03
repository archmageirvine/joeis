package irvine.oeis.a341;

import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A341257 Positions of palindromes in the ordering of all 01-words defined at A341256.
 * @author Gregory Morse
 */
public class A341257 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A341257() {
    super(A341256.words(), Condition.PALINDROME);
  }
}
