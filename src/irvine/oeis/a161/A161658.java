package irvine.oeis.a161;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A161658 a(n) = the largest multiple of {the sum of the prime-factorization exponents of n} that is &lt;= n.
 * @author Gregory Morse
 */
public class A161658 extends LambdaSequence {

  /** Construct the sequence. */
  public A161658() {
    super(1, n ->
      Z.valueOf(n).equals(Z.ONE) ? Z.ZERO : Z.valueOf(n).subtract(Z.valueOf(n)
        .mod(Functions.BIG_OMEGA.z(n))));
  }
}
