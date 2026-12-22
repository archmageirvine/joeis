package irvine.oeis.a209;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A209623 Primes separated from their adjacent next primes by a prime number of successive composites.
 * @author Gregory Morse
 */
public class A209623 extends FilterSequence {

  /** Construct the sequence. */
  public A209623() {
    super(1, new A000040(), n -> Functions.NEXT_PRIME.z(n).subtract(n).subtract(1).abs().isProbablePrime());
  }
}
