package irvine.oeis.a339;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A339562 Squarefree numbers with no prime index dividing all the other prime indices.
 * @author Gregory Morse
 */
public class A339562 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A339562() {
    super(true, p -> distinct(p) && Arrays.stream(p).anyMatch(v -> v % p[p.length - 1] != 0));
  }
}
