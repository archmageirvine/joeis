package irvine.oeis.a360;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A360668 Numbers &gt; 1 whose greatest prime index is not divisible by their number of prime factors (bigomega).
 * @author Gregory Morse
 */
public class A360668 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A360668() {
    super(false, p -> p[0] % p.length != 0);
  }
}
