package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A117483 Numbers k for which pi(phi(k)) equals phi(pi(k)).
 * @author Gregory Morse
 */
public class A117483 extends FilterSequence {

  /** Construct the sequence. */
  public A117483() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Functions.PRIME_PI.z(Functions.PHI.z(n)).equals(Functions.PHI.z(Functions.PRIME_PI.z(n))));
  }
}
