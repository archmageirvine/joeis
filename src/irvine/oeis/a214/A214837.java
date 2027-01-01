package irvine.oeis.a214;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a320.A320881;

/**
 * A214837 Primes not expressible as the sum of a prime and its digit sum.
 * @author Gregory Morse
 */
public class A214837 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A214837() {
    super(1, new A000040(), new A320881());
  }
}
