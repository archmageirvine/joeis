package irvine.oeis.a344;

import irvine.oeis.a342.A342910;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A344166 Positions of palindromes in A342910.
 * @author Gregory Morse
 */
public class A344166 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A344166() {
    super(A342910.words(), Condition.PALINDROME);
  }
}
