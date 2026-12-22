package irvine.oeis.a382;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A382208 Numbers k for which pi(bigomega(k)) = omega(k).
 * @author Gregory Morse
 */
public class A382208 extends FilterSequence {

  /** Construct the sequence. */
  public A382208() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PRIME_PI.z(Functions.BIG_OMEGA.z(n)).equals(Functions.OMEGA.z(n)));
  }
}
