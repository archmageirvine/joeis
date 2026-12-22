package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A167513 Primes p such that (p reversed)-4 is also prime.
 * @author Gregory Morse
 */
public class A167513 extends FilterSequence {

  /** Construct the sequence. */
  public A167513() {
    super(1, new A000040().skip(1), n -> Functions.REVERSE.z(10, n).subtract(4).isProbablePrime());
  }
}
