package irvine.oeis.a372;

import irvine.oeis.FilterPositionSequence;

/**
 * A372742 Numbers k such that there is a unique number m for which the sum of the aliquot coreful divisors of m (A336563) is k.
 * @author Gregory Morse
 */
public class A372742 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A372742() {
    super(1, 1, new A372739(), 1);
  }
}
