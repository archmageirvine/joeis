package irvine.oeis.a342;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A342193 Numbers with no prime index dividing all the other prime indices.
 * @author Gregory Morse
 */
public class A342193 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A342193() {
    super(true, p -> Arrays.stream(p).anyMatch(v -> v % p[p.length - 1] != 0));
  }
}
