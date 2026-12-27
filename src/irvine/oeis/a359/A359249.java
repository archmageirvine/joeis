package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A359249 a(n) is the number of primes p such that (n/p)^2 + 1 is prime.
 * @author Gregory Morse
 */
public class A359249 extends LambdaSequence {

  /** Construct the sequence. */
  public A359249() {
    super(1, A359249::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), p ->
      Z.valueOf(p.isProbablePrime() && Z.valueOf(n)
      .divide(p)
      .square()
      .add(Z.ONE).isProbablePrime()
      ? 1
      : 0));
  }
}
