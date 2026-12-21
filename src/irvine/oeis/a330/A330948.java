package irvine.oeis.a330;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A330948 Nonprime numbers whose prime indices are not all prime numbers.
 * @author Gregory Morse
 */
public class A330948 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A330948() {
    super(false, p -> p.length > 1 && Arrays.stream(p).anyMatch(k -> !prime(k)));
  }
}
