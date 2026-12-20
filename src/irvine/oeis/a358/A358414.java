package irvine.oeis.a358;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RoughAbundancy;

/**
 * A358414 Smallest 4-abundant number (sigma(x) &gt; 4x) which is not divisible by any of the first n primes.
 * @author Georg Fischer
 */
public class A358414 extends LambdaSequence {

  /** Construct the sequence. */
  public A358414() {
    super(0, n -> RoughAbundancy.least(n, 4, true));
  }
}
