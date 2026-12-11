package irvine.oeis.a234;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.group.PrimeRootConditions.PrimeArgument;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A234972 Least prime p &lt; prime(n) such that 2^p - 1 is a primitive root modulo prime(n), or 0 if such a prime p does not exist.
 * @author Gregory Morse
 */
public class A234972 extends LambdaSequence {

  /** Construct the sequence. */
  public A234972() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).arguments(PrimeArgument.MERSENNE, false, true, false)));
  }
}
