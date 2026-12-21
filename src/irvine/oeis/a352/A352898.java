package irvine.oeis.a352;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a046.A046523;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A352898 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = [A046523(n), A352892(n)], except f(n) = -n when &lt;= 2.
 * @author Gregory Morse
 */
public class A352898 extends RestrictedGrowthTransformSequence {

  // Compare before the injective unary decoding in A352892. Construct
  // A156552 by setting one bit per prime factor, skipping runs of zeros.
  private static Z key(final long n) {
    if (n <= 2) {
      return Z.valueOf(-n);
    }
    Z code = Z.ZERO;
    int k = 0;
    final FactorSequence fs = Jaguar.factor(n);
    for (final Z p : fs.toZArray()) {
      final int pos = Functions.PRIME_PI.i(p) - 1;
      for (int j = 0; j < fs.getExponent(p); ++j) {
        code = code.setBit(pos + k++);
      }
    }
    return Functions.COLLATZ.z(code).makeOdd();
  }

  /** Construct the sequence. */
  public A352898() {
    super(1, new A046523(), new LambdaSequence(1, A352898::key));
  }
}
