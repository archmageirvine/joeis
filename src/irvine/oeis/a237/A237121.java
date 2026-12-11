package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.group.PrimeRootConditions.PrimeArgument;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A237121 Number of primes p &lt; prime(n)/2 such that P(p) is a primitive root modulo prime(n), where P(.) is the partition function given by A000041.
 * @author Gregory Morse
 */
public class A237121 extends LambdaSequence {

  /** Construct the sequence. */
  public A237121() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).arguments(PrimeArgument.PARTITION, true, false, false)));
  }
}
