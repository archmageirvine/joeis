package irvine.oeis.a378;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A378703 Primes p such that 2^(nextprime(p) - p) + p is prime.
 * @author Gregory Morse
 */
public class A378703 extends FilterSequence {

  /** Construct the sequence. */
  public A378703() {
    super(1, new A000040(), p -> Z.ONE.shiftLeft(Functions.NEXT_PRIME.z(p).subtract(p).intValueExact()).add(p).isProbablePrime());
  }
}
