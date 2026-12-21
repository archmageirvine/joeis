package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A227623 Numbers k such that phi(k) + pi(k) is prime.
 * @author Gregory Morse
 */
public class A227623 extends FilterSequence {

  /** Construct the sequence. */
  public A227623() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PHI.z(n).add(Functions.PRIME_PI.z(n)).isProbablePrime());
  }
}
