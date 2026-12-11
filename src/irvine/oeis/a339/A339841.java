package irvine.oeis.a339;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A339841 Numbers that can be factored into distinct primes or semiprimes in exactly one way.
 * @author Gregory Morse
 */
public class A339841 extends FilterSequence {

  /** Construct the sequence. */
  public A339841() {
    super(1, new A000027(), n -> new A339839().a(n).isOne());
  }
}
