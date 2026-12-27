package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A237582 a(n) = |{0 &lt; k &lt; n: pi(n + k^2) is prime}|, where pi(.) is given by A000720.
 * @author Gregory Morse
 */
public class A237582 extends LambdaSequence {

  /** Construct the sequence. */
  public A237582() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Z.valueOf(n).subtract(1).longValueExact(),
        k -> Functions.PRIME_PI.z(Z.valueOf(k).square().add(n)).isProbablePrime() ? Z.ONE : Z.ZERO));
  }
}
