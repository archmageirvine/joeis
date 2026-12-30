package irvine.oeis.a372;

import irvine.oeis.FilterPositionSequence;

/**
 * A372740 Coreful untouchable numbers: numbers that are not the sum of aliquot coreful divisors (A336563) of any number.
 * @author Gregory Morse
 */
public class A372740 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A372740() {
    super(1, 1, new A372739(), 0);
  }
}
