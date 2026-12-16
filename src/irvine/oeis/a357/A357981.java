package irvine.oeis.a357;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A357981 Numbers whose prime indices have only prime numbers as their own prime indices.
 * @author Gregory Morse
 */
public class A357981 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A357981() {
    super(true, p -> Arrays.stream(p).allMatch(v -> Arrays.stream(indices(v)).allMatch(k -> prime(k))));
  }
}
