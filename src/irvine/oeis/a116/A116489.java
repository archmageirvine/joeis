package irvine.oeis.a116;

import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A116489 Number of factorizations of n into odious numbers &gt; 1.
 * @author Gregory Morse
 */
public class A116489 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A116489() {
    super(n -> (n.bitCount() & 1) != 0, false);
  }
}
