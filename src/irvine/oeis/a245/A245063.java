package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A245063 Primes p such that (p reversed)-1 is not a prime.
 * @author Gregory Morse
 */
public class A245063 extends FilterSequence {

  /** Construct the sequence. */
  public A245063() {
    super(1, new A000040(), n -> !Functions.REVERSE.z(10, n).subtract(1).isProbablePrime());
  }
}
