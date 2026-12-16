package irvine.oeis.a363;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A363949 Numbers whose prime indices have mean 1 when rounded down.
 * @author Gregory Morse
 */
public class A363949 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A363949() {
    super(false, p -> sum(p) < 2L * p.length);
  }
}
