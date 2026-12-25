package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A325502 Heinz number of row n of Pascal's triangle A007318.
 * @author Gregory Morse
 */
public class A325502 extends LambdaSequence {

  /** Construct the sequence. */
  public A325502() {
    super(0, A325502::heinz);
  }

  private static Z heinz(final long n) {
    Z result = Z.ONE;
    for (long k = 0; k <= n; ++k) {
      result = result.multiply(Functions.PRIME.z(Binomial.binomial(n, k)));
    }
    return result;
  }
}
