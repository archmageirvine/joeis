package irvine.oeis.a271;

import irvine.oeis.DifferenceSequence;

/**
 * A271356 Difference sequence of the sequence A271354 of the increasing sequence of products of two distinct Fibonacci numbers greater than 1.
 * @author Gregory Morse
 */
public class A271356 extends DifferenceSequence {

  /** Construct the sequence. */
  public A271356() {
    super(1, new A271354());
  }
}
