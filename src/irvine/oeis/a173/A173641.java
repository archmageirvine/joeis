package irvine.oeis.a173;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A173641 Primes p such that p^2+4 and p^2-6 are both prime.
 * @author Gregory Morse
 */
public class A173641 extends FilterSequence {

  /** Construct the sequence. */
  public A173641() {
    super(1, new A000040(), n -> n.square().add(4).isProbablePrime() && n.square().subtract(6).isProbablePrime());
  }
}
