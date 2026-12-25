package irvine.oeis.a384;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A384282 a(n) is the n-th q-Catalan number for q=n.
 * @author Gregory Morse
 */
public class A384282 extends LambdaSequence {

  static Z catalan(final long n, final long q) {
    if (q == 0 || n == 0) {
      return Z.ONE;
    }
    if (q == 1) {
      return Functions.CATALAN.z(n);
    }
    final Z qInteger = Z.valueOf(q).pow(n + 1).subtract(1).divide(q - 1);
    return Binomial.gaussianBinomial(2 * n, n, q).divide(qInteger);
  }

  /** Construct the sequence. */
  public A384282() {
    super(0, n -> catalan(n, n));
  }
}
