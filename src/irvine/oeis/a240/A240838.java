package irvine.oeis.a240;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A240838 Primes p such that prime(p) + 2*p^2 is prime.
 * @author Gregory Morse
 */
public class A240838 extends FilterSequence {

  /** Construct the sequence. */
  public A240838() {
    super(1, new A000040(), p -> Functions.PRIME.z(p).add(p.square().multiply2()).isProbablePrime());
  }
}
