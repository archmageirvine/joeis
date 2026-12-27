package irvine.oeis.a163;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A163384 Values of n for which the ratio A161865/A161867 is greater than 1/2.
 * @author Gregory Morse
 */
public class A163384 extends FilterSequence {

  /** Construct the sequence. */
  public A163384() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(n.multiply(2).add(1).subtract(Functions.PRIME_PI.z(n.add(1).square())
        .subtract(Functions.PRIME_PI.z(n.square()))), n.multiply(4).add(4).subtract(Functions.PRIME_PI.z(n
        .add(2).square()).subtract(Functions.PRIME_PI.z(n.square())))).compareTo(new Q(1, 2)) > 0);
  }
}
