package irvine.oeis.a136;

import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.PrimeLogSum;

/**
 * A136271 Decimal expansion of sum log(p)/p^2 over the primes p=2,3,5,7,11,...
 * @author Gregory Morse
 */
public class A136271 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A136271() {
    super(0, new PrimeLogSum(2, true));
  }
}
