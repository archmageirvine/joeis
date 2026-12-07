package irvine.oeis.a348;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a347.A347113;

/**
 * A348784 Indices of primes in A347113.
 * @author Gregory Morse
 */
public class A348784 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A348784() {
    super(1, 1, new A347113(), PRIME);
  }
}
