package irvine.oeis.a155;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A155703 Primes p such that 2*p^2 + 16*p + 23 is also prime.
 * @author Gregory Morse
 */
public class A155703 extends FilterSequence {

  /** Construct the sequence. */
  public A155703() {
    super(1, new A000040(), n -> n.square().multiply(2).add(n.multiply(16)).add(23).isProbablePrime());
  }
}
