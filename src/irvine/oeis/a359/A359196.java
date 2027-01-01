package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a307.A307223;

/**
 * A359196 a(n) is the number of subsets of the divisors of n which sum to n+1.
 * @author Gregory Morse
 */
public class A359196 extends LambdaSequence {

  /** Construct the sequence. */
  public A359196() {
    super(1, n -> n == 1 ? Z.ZERO : A307223.counts(n)[Math.toIntExact(n + 1)]);
  }
}
