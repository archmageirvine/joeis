package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A350743 Number of numbers k, 1 &lt;= k &lt;= n, such that k | sigma_k(n).
 * @author Gregory Morse
 */
public class A350743 extends LambdaSequence {

  /** Construct the sequence. */
  public A350743() {
    super(1, n ->
      Integers.SINGLETON.sum(1, n, k -> Functions.SIGMA.z(k, Z.valueOf(n))
        .mod(Z.valueOf(k)).equals(Z.ZERO) ? Z.ONE : Z.ZERO));
  }
}
