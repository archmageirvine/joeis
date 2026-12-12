package irvine.oeis.a243;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A243403 Number of primes p &lt; n such that p*(n-p) is a primitive root modulo prime(n).
 * @author Gregory Morse
 */
public class A243403 extends LambdaSequence {

  /** Construct the sequence. */
  public A243403() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).rankProducts(n, true)));
  }
}
