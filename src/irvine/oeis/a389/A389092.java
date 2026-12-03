package irvine.oeis.a389;

import irvine.factor.util.PrimeShiftFactors;
import irvine.oeis.transform.PrimeShiftStatisticSequence;

/**
 * A389092 Completely multiplicative with a(2) = 3 and a(p) the next prime congruent to p modulo 4 for odd primes p.
 * @author Gregory Morse
 */
public class A389092 extends PrimeShiftStatisticSequence {

  /** Construct the sequence. */
  public A389092() {
    super(PrimeShiftFactors.sameResidue(), 1, (f, g) -> g.product());
  }
}
