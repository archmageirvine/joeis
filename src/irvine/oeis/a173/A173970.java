package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A173970 Primes p such that 2*p-NextPrime are prime numbers.
 * @author Gregory Morse
 */
public class A173970 extends FilterSequence {

  /** Construct the sequence. */
  public A173970() {
    super(1, new A000040(), n -> n.multiply(2).subtract(Functions.NEXT_PRIME.z(n)).abs().isProbablePrime());
  }
}
