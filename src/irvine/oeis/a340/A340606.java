package irvine.oeis.a340;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A340606 Numbers whose prime indices (A112798) are all divisors of the number of prime factors (A001222).
 * @author Gregory Morse
 */
public class A340606 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A340606() {
    super(true, p -> Arrays.stream(p).allMatch(v -> p.length % v == 0));
  }
}
