package irvine.oeis.a393;

import irvine.oeis.FilterPositionSequence;

/**
 * A393065 Numbers k such that A020639(k') = A053669(k) and A053669(k') = A020639(k), where k' stands for the arithmetic derivative of k, A020639 returns the least prime factor of its argument, and A053669 is the least prime not dividing its argument.
 * @author Gregory Morse
 */
public class A393065 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A393065() {
    super(0, new A393064(), 1);
  }
}
