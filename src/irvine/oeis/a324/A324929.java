package irvine.oeis.a324;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A324929 Numbers whose product of prime indices is even.
 * @author Gregory Morse
 */
public class A324929 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A324929() {
    super(false, p -> even(p) > 0);
  }
}
