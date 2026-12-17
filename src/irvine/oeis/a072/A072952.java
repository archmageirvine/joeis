package irvine.oeis.a072;

import irvine.oeis.a001.A001620;
import irvine.oeis.prime.PrimePrefixSequence;

/**
 * A072952 Primes obtained as initial segments of the decimal expansion of the Euler-Mascheroni constant gamma = 0.5772... .
 * @author Georg Fischer
 */
public class A072952 extends PrimePrefixSequence {

  /** Construct the sequence. */
  public A072952() {
    super(new A001620(), 4);
  }
}
