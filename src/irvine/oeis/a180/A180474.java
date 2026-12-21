package irvine.oeis.a180;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A180474 Primes p such that p^5 + p^3 + 1 is a prime.
 * @author Gregory Morse
 */
public class A180474 extends FilterSequence {

  /** Construct the sequence. */
  public A180474() {
    super(1, new A000040(), p -> p.pow(3).multiply(p.square().add(1)).add(1).isProbablePrime());
  }
}
