package irvine.oeis.a371;

import irvine.oeis.EqualBlockSums;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A371955 Numbers with triquanimous prime indices.
 * @author Gregory Morse
 */
public class A371955 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A371955() {
    super(false, p -> EqualBlockSums.split(p, 3));
  }
}
