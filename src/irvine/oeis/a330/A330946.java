package irvine.oeis.a330;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A330946 Odd numbers whose prime indices are not all prime numbers.
 * @author Gregory Morse
 */
public class A330946 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A330946() {
    super(false, p -> p[p.length - 1] > 1 && Arrays.stream(p).anyMatch(k -> !prime(k)));
  }
}
