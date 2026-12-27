package irvine.oeis.a228;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A228828 Numbers n such that n^2 + pi(n) is prime.
 * @author Gregory Morse
 */
public class A228828 extends FilterSequence {

  /** Construct the sequence. */
  public A228828() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.square().add(Functions.PRIME_PI.z(n)).isProbablePrime());
  }
}
