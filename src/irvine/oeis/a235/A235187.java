package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A235187 Number of ordered ways to write 2*n = p + q with p, q and prime(p) + q - 1 all prime.
 * @author Gregory Morse
 */
public class A235187 extends LambdaSequence {

  /** Construct the sequence. */
  public A235187() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Z.TWO.multiply(n).subtract(1)).longValueExact(),
        k -> (Z.TWO.multiply(n)
        .subtract(Functions.PRIME.z(k)).isProbablePrime() && Functions.PRIME.z(Functions.PRIME.z(k))
        .add(Z.TWO.multiply(n)).subtract(Functions.PRIME.z(k))
        .subtract(1).isProbablePrime()) ? Z.ONE : Z.ZERO));
  }
}
