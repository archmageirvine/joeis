package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A237715 Number of ordered ways to write n = p + q (q &gt; 0) with p, prime(p) - p + 1 and prime(prime(q)) - prime(q) + 1 all prime.
 * @author Gregory Morse
 */
public class A237715 extends LambdaSequence {

  /** Construct the sequence. */
  public A237715() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Z.valueOf(n).subtract(1)).longValueExact(),
        k -> (Functions.PRIME.z(Functions.PRIME.z(k)).subtract(Functions.PRIME.z(k))
        .add(1).isProbablePrime() && Functions.PRIME.z(Functions.PRIME.z(Z.valueOf(n)
        .subtract(Functions.PRIME.z(k)))).subtract(Functions.PRIME.z(Z.valueOf(n)
        .subtract(Functions.PRIME.z(k)))).add(1).isProbablePrime()) ? Z.ONE : Z.ZERO));
  }
}
