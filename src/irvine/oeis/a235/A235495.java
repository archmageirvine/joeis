package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A235495 Numbers n such that pi(2n) divides n.
 * @author Gregory Morse
 */
public class A235495 extends FilterSequence {

  /** Construct the sequence. */
  public A235495() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> new Q(n, Functions.PRIME_PI.z(n.multiply(2))).isInteger());
  }
}
