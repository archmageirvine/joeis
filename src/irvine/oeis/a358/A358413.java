package irvine.oeis.a358;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RoughAbundancy;

/**
 * A358413 Smallest 3-abundant number (sigma(x) &gt; 3x) which is not divisible by any of the first n primes.
 * @author Georg Fischer
 */
public class A358413 extends LambdaSequence {

  /** Construct the sequence. */
  public A358413() {
    super(0, n -> RoughAbundancy.least(n, 3, true));
  }
}
