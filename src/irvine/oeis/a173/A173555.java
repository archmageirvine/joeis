package irvine.oeis.a173;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A173555 Primes p such that 5+38*p^2 is also prime.
 * @author Gregory Morse
 */
public class A173555 extends FilterSequence {

  /** Construct the sequence. */
  public A173555() {
    super(1, new A000040(), n -> n.square().multiply(38).add(5).isProbablePrime());
  }
}
