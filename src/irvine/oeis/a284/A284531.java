package irvine.oeis.a284;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A284531 Primes p such that 6p - 5 and 6p + 5 are consecutive primes.
 * @author Gregory Morse
 */
public class A284531 extends FilterSequence {

  /** Construct the sequence. */
  public A284531() {
    super(1, new A000040(), n ->
      n.multiply(6).subtract(5).abs().isProbablePrime() && Functions.NEXT_PRIME.z(n.multiply(6)
        .subtract(5)).equals(n.multiply(6).add(5)));
  }
}
