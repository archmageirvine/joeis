package irvine.oeis.a342;

import irvine.oeis.a341.A341334;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A342750 Positions of palindromes in A341334.
 * @author Gregory Morse
 */
public class A342750 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A342750() {
    super(A341334.words(), Condition.PALINDROME);
  }
}
