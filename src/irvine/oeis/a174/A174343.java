package irvine.oeis.a174;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A174343 Primes p such that p^3+p^2+15*p+18 is also prime.
 * @author Gregory Morse
 */
public class A174343 extends FilterSequence {

  /** Construct the sequence. */
  public A174343() {
    super(1, new A000040(), n -> n.pow(3).add(n.square()).add(n.multiply(15)).add(18).isProbablePrime());
  }
}
