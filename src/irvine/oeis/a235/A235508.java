package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A235508 Number of ways to write 2*n = p + q with q &gt; 0 such that p, p*(p+1) - prime(p) and prime(q) - q + 1 are all prime.
 * @author Gregory Morse
 */
public class A235508 extends LambdaSequence {

  /** Construct the sequence. */
  public A235508() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Z.TWO.multiply(n).subtract(1)).longValueExact(),
        k -> (Functions.PRIME.z(k).multiply(Functions.PRIME.z(k).add(1))
        .subtract(Functions.PRIME.z(Functions.PRIME.z(k))).isProbablePrime() && Functions.PRIME.z(Z.TWO
        .multiply(n).subtract(Functions.PRIME.z(k))).subtract(Z.TWO.multiply(n)
        .subtract(Functions.PRIME.z(k))).add(1).isProbablePrime()) ? Z.ONE : Z.ZERO));
  }
}
