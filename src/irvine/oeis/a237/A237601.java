package irvine.oeis.a237;

import irvine.math.z.Z;
import irvine.oeis.prime.TruncatablePrimes;
import irvine.oeis.recur.PaddingSequence;

/**
 * A237601 Number of n-digit right-truncatable primes in base 16.
 * @author Georg Fischer
 */
public class A237601 extends PaddingSequence {

  /** Construct the sequence. */
  public A237601() {
    super(1, new TruncatablePrimes(16, false, TruncatablePrimes.Output.COUNT).getInitTerms(), new Z[] {Z.ZERO});
  }
}
