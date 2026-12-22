package irvine.oeis.a269;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A269849 a(n) = number of integers k &lt;= n for which prime(k+1)-prime(k) is not a multiple of three.
 * @author Gregory Morse
 */
public class A269849 extends LambdaSequence {

  /** Construct the sequence. */
  public A269849() {
    super(1, n ->
      Integers.SINGLETON.sum(1, n, k -> !Functions.PRIME.z(Z.valueOf(k).add(1))
        .subtract(Functions.PRIME.z(k)).mod(Z.THREE).equals(Z.ZERO) ? Z.ONE : Z.ZERO));
  }
}
