package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A237168 Number of ways to write 2*n - 1 = 2*p + q with p, q, phi(p+1) - 1 and phi(p+1) + 1 all prime, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A237168 extends LambdaSequence {

  /** Construct the sequence. */
  public A237168() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Z.valueOf(n).subtract(1)).longValueExact(),
        k -> ((Functions.PHI.z(Functions.PRIME.z(k).add(1))
        .subtract(1).abs().isProbablePrime() && Functions.PHI.z(Functions.PRIME.z(k).add(1))
        .add(1).abs().isProbablePrime()) && Z.TWO.multiply(n).subtract(1).subtract(Functions.PRIME.z(k)
        .multiply(2)).abs().isProbablePrime()) ? Z.ONE : Z.ZERO));
  }
}
