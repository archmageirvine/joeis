package irvine.oeis.a199;

import irvine.oeis.FiniteSequence;

/**
 * A199818 Odd numbers producing 20 even numbers in the Collatz iteration.
 * @author Gregory Morse
 */
public class A199818 extends FiniteSequence {

  /** Construct the sequence. */
  public A199818() {
    super(1, FINITE, A199636.row(20));
  }
}
