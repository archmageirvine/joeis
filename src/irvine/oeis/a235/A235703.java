package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A235703 Number of ordered ways to write n = p + q with p a term of A234695 and q a term of A235592.
 * @author Gregory Morse
 */
public class A235703 extends LambdaSequence {

  /** Construct the sequence. */
  public A235703() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Z.valueOf(n).subtract(1)).longValueExact(),
        k -> (Functions.PRIME.z(Functions.PRIME.z(k)).subtract(Functions.PRIME.z(k))
        .add(1).abs().isProbablePrime() && Z.valueOf(n).subtract(Functions.PRIME.z(k))
        .multiply(Z.valueOf(n).subtract(Functions.PRIME.z(k)).add(1))
        .subtract(Functions.PRIME.z(Z.valueOf(n)
        .subtract(Functions.PRIME.z(k)))).abs().isProbablePrime()) ? Z.ONE : Z.ZERO));
  }
}
