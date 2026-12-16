package irvine.oeis.a359;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A359908 Numbers whose prime indices have integer median.
 * @author Gregory Morse
 */
public class A359908 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A359908() {
    super(false, p -> (median2(p) & 1) == 0);
  }
}
