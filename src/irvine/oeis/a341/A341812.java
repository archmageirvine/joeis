package irvine.oeis.a341;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A341812 Primes p such that p#-1 is divisible by the next prime after p.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A341812 extends LambdaSequence {

  private static final A341804 PRIMES = new A341804();

  /** Construct the sequence. */
  public A341812() {
    super(1, n -> Functions.PREV_PRIME.z(PRIMES.a(n + 1)));
  }
}
