package irvine.oeis.a363;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A363951
 * @author Gregory Morse
 */
public class A363951 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A363951() {
    super(false, p -> sum(p) == (long) p.length * p.length);
  }
}
