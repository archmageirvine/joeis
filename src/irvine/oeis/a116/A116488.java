package irvine.oeis.a116;

import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A116488 Number of factorizations of n into evil numbers.
 * @author Gregory Morse
 */
public class A116488 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A116488() {
    super(n -> (n.bitCount() & 1) == 0, false);
  }
}
