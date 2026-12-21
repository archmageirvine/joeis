package irvine.oeis.a199;

import irvine.oeis.FiniteSequence;

/**
 * A199817 Odd numbers producing 10 even numbers in the Collatz iteration.
 * @author Gregory Morse
 */
public class A199817 extends FiniteSequence {

  /** Construct the sequence. */
  public A199817() {
    super(1, FINITE, A199636.row(10));
  }
}
