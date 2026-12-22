package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A167496 Primes p such that (p reversed)-10 is also a prime.
 * @author Gregory Morse
 */
public class A167496 extends FilterSequence {

  /** Construct the sequence. */
  public A167496() {
    super(1, new A000040().skip(4), n -> Functions.REVERSE.z(10, n).subtract(10).isProbablePrime());
  }
}
