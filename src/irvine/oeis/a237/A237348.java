package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A237348 Number of ordered ways to write n = k + m with k &gt; 0 and m &gt; 0 such that prime(k) + 4 and prime(prime(m)) + 4 are both prime.
 * @author Gregory Morse
 */
public class A237348 extends LambdaSequence {

  /** Construct the sequence. */
  public A237348() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Z.valueOf(n).subtract(1).longValueExact(), k -> (Functions.PRIME.z(k)
        .add(4).isProbablePrime() && Functions.PRIME.z(Functions.PRIME.z(Z.valueOf(n).subtract(k)))
        .add(4).isProbablePrime()) ? Z.ONE : Z.ZERO));
  }
}
