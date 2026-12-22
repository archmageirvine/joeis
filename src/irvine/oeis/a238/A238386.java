package irvine.oeis.a238;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A238386 a(n) = |{0 &lt; k &lt; n-1: p = prime(k) + pi(n-k) and p + 2 are both prime}|, where pi(.) is given by A000720.
 * @author Gregory Morse
 */
public class A238386 extends LambdaSequence {

  /** Construct the sequence. */
  public A238386() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Z.valueOf(n).subtract(2).longValueExact(), k -> (Functions.PRIME.z(k)
        .add(Functions.PRIME_PI.z(Z.valueOf(n)
        .subtract(k))).abs().isProbablePrime() && Functions.PRIME.z(k)
        .add(Functions.PRIME_PI.z(Z.valueOf(n).subtract(k)))
        .add(2).abs().isProbablePrime()) ? Z.ONE : Z.ZERO));
  }
}
