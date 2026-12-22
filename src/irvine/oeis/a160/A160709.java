package irvine.oeis.a160;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A160709 Centuries containing a prime number of primes.
 * @author Gregory Morse
 */
public class A160709 extends FilterSequence {

  /** Construct the sequence. */
  public A160709() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PRIME_PI.z(n.multiply(100)).subtract(Functions.PRIME_PI.z(n.subtract(1)
        .multiply(100))).isProbablePrime());
  }
}
