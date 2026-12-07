package irvine.oeis.a348;

import irvine.oeis.FilterSequence;
import irvine.oeis.a347.A347113;

/**
 * A348779 Primes in A347113 in order of appearance.
 * @author Gregory Morse
 */
public class A348779 extends FilterSequence {

  /** Construct the sequence. */
  public A348779() {
    super(1, new A347113(), PRIME);
  }
}
