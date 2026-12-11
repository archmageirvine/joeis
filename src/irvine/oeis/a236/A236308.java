package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.group.PrimeRootConditions.PrimeArgument;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A236308 Number of primes q &lt; prime(n)/2 such that the Catalan number C(q) is a primitive root modulo prime(n).
 * @author Gregory Morse
 */
public class A236308 extends LambdaSequence {

  /** Construct the sequence. */
  public A236308() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).arguments(PrimeArgument.CATALAN, true, false, false)));
  }
}
