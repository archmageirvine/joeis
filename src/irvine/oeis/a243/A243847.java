package irvine.oeis.a243;

import irvine.math.function.Functions;
import irvine.math.group.PrimeRootConditions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A243847 a(n) = |{0 &lt; k &lt; n: prime(k) is a primitive root modulo prime(n) and also a primitive root modulo prime(2*n)}|.
 * @author Gregory Morse
 */
public class A243847 extends LambdaSequence {

  /** Construct the sequence. */
  public A243847() {
    super(1, n -> Z.valueOf(new PrimeRootConditions(Functions.PRIME.l(n)).commonPrimes(Functions.PRIME.l(Math.multiplyExact(2, n)))));
  }
}
