package irvine.oeis.a340;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A340104 Products of distinct primes of nonprime index (A007821).
 * @author Gregory Morse
 */
public class A340104 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A340104() {
    super(true, p -> distinct(p) && Arrays.stream(p).noneMatch(A340104::prime));
  }
}
