package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.group.PrimeRootConditions.PrimeArgument;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A237594 Number of primes p &lt; prime(n)/2 such that the Bell number B(p) is a primitive root modulo prime(n).
 * @author Gregory Morse
 */
public class A237594 extends LambdaSequence {

  /** Construct the sequence. */
  public A237594() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).arguments(PrimeArgument.BELL, true, false, false)));
  }
}
