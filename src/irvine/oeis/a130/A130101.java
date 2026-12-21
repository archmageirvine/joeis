package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A130101 Primes prime(k) such that 10*prime(k) + prime(k+1) is not prime.
 * @author Gregory Morse
 */
public class A130101 extends FilterSequence {

  /** Construct the sequence. */
  public A130101() {
    super(1, new A000040(), n -> !n.multiply(10).add(Functions.NEXT_PRIME.z(n)).abs().isProbablePrime());
  }
}
