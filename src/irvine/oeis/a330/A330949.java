package irvine.oeis.a330;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A330949 Odd nonprime numbers whose prime indices are not all prime numbers.
 * @author Gregory Morse
 */
public class A330949 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A330949() {
    super(false, p -> p.length > 1 && p[p.length - 1] > 1 && Arrays.stream(p).anyMatch(k -> !prime(k)));
  }
}
