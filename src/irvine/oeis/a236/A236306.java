package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.group.PrimeRootConditions.PrimeArgument;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A236306 Least prime p &lt; prime(n) for which both p and p! are primitive roots modulo prime(n), or 0 if such a prime does not exist.
 * @author Gregory Morse
 */
public class A236306 extends LambdaSequence {

  /** Construct the sequence. */
  public A236306() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).arguments(PrimeArgument.FACTORIAL, false, true, true)));
  }
}
