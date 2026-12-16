package irvine.oeis.a302;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A302540 Numbers whose prime indices other than 1 are prime numbers.
 * @author Gregory Morse
 */
public class A302540 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A302540() {
    super(true, p -> Arrays.stream(p).allMatch(v -> v == 1 || prime(v)));
  }
}
