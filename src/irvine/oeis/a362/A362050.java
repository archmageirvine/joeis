package irvine.oeis.a362;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A362050 Numbers whose prime indices satisfy: (length) = 2*(median).
 * @author Gregory Morse
 */
public class A362050 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A362050() {
    super(false, p -> p.length == median2(p));
  }
}
