package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A128547 Primes p such that p*q-p-q is prime where q=nextprime(p).
 * @author Gregory Morse
 */
public class A128547 extends FilterSequence {

  /** Construct the sequence. */
  public A128547() {
    super(1, new A000040(), n ->
      n.multiply(Functions.NEXT_PRIME.z(n)).subtract(n)
        .subtract(Functions.NEXT_PRIME.z(n)).abs().isProbablePrime());
  }
}
