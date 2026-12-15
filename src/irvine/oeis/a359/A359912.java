package irvine.oeis.a359;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A359912
 * @author Gregory Morse
 */
public class A359912 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A359912() {
    super(true, p -> (median2(p) & 1) != 0);
  }
}
