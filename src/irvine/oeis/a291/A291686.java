package irvine.oeis.a291;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A291686 Numbers whose prime indices other than 1 are distinct prime numbers.
 * @author Gregory Morse
 */
public class A291686 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A291686() {
    super(true, p -> Arrays.stream(p).filter(v -> v > 1).allMatch(v -> prime(v) && Arrays.stream(p).filter(k -> k == v).count() == 1));
  }
}
