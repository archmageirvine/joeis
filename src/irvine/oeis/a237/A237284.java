package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A237284 Number of ordered ways to write 2*n = p + q with p, q and A000720(p) all prime.
 * @author Gregory Morse
 */
public class A237284 extends LambdaSequence {

  /** Construct the sequence. */
  public A237284() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Functions.PRIME_PI.z(Z.TWO.multiply(n)
        .subtract(1))).longValueExact(), k -> Z.TWO.multiply(n)
        .subtract(Functions.PRIME.z(Functions.PRIME.z(k))).isProbablePrime() ? Z.ONE : Z.ZERO));
  }
}
