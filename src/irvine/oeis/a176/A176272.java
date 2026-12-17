package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A176272 Primes of the form 2(10^n-1)/3 * 10^ceiling(log_10(n+1)) + n.
 * @author Georg Fischer
 */
public class A176272 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A176272() {
    super(new LambdaSequence(1, n -> new Z("6".repeat(Math.toIntExact(n)) + n)));
  }
}
