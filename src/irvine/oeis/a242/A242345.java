package irvine.oeis.a242;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.group.PrimeRootConditions.PrimeArgument;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A242345 Number of primes p &lt; prime(n) with p and 2^p - p both primitive roots modulo prime(n).
 * @author Gregory Morse
 */
public class A242345 extends LambdaSequence {

  /** Construct the sequence. */
  public A242345() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).arguments(PrimeArgument.POWER_MINUS_EXPONENT, false, false, true)));
  }
}
