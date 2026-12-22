package irvine.oeis.a389;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A389954 Numbers k such that phi(k) = pi(k) + Omega(k).
 * @author Gregory Morse
 */
public class A389954 extends FilterSequence {

  /** Construct the sequence. */
  public A389954() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PHI.z(n).equals(Functions.PRIME_PI.z(n).add(Functions.BIG_OMEGA.z(n))));
  }
}
