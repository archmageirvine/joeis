package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.group.PrimeRootConditions.PrimeArgument;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A236966 Number of primes p &lt; prime(n)/2 such that 2^p - 1 is a primitive root modulo prime(n).
 * @author Gregory Morse
 */
public class A236966 extends LambdaSequence {

  /** Construct the sequence. */
  public A236966() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).arguments(PrimeArgument.MERSENNE, true, false, false)));
  }
}
