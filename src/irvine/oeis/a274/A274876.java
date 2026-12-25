package irvine.oeis.a274;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A274876 The number of ways (2n)^2 is expressible as (p+1)(q+1) where p and q are distinct primes.
 * @author Gregory Morse
 */
public class A274876 extends LambdaSequence {

  /** Construct the sequence. */
  public A274876() {
    super(1, A274876::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(4)
      .multiply(Z.valueOf(n)
      .pow(2)), d ->
      Z.valueOf(d.compareTo(Z.TWO.multiply(Z.valueOf(n))) < 0 && d.subtract(Z.ONE).isProbablePrime() && Z.valueOf(4)
      .multiply(Z.valueOf(n)
      .pow(2))
      .divide(d)
      .subtract(Z.ONE).isProbablePrime()
      ? 1
      : 0));
  }
}
