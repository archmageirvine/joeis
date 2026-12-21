package irvine.oeis.a339;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A339563 Squarefree numbers &gt; 1 whose smallest prime index divides all the other prime indices.
 * @author Gregory Morse
 */
public class A339563 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A339563() {
    super(false, p -> distinct(p) && Arrays.stream(p).allMatch(v -> v % p[p.length - 1] == 0));
  }
}
