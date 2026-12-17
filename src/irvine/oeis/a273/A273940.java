package irvine.oeis.a273;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A273940 Primes of the form 5^m - m.
 * @author Georg Fischer
 */
public class A273940 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A273940() {
    super(new LambdaSequence(1, n -> Z.FIVE.pow(n).subtract(n)));
  }
}
