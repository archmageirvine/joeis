package irvine.oeis.a226;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A226532 If n = Product_{i&gt;0} prime(i)^e(i), then a(n) = Product_{i&gt;0} prime(i)^(XOR_{j&gt;=i} e(j)), where XOR is bitwise XOR.
 * @author Gregory Morse
 */
public class A226532 extends LambdaSequence {

  /** Construct the sequence. */
  public A226532() {
    this(false);
  }

  protected A226532(final boolean inverse) {
    super(1, n -> {
      if (n == 1) {
        return Z.ONE;
      }
      final FactorSequence fs = Jaguar.factor(n);
      Z res = Z.ONE;
      int carry = 0;
      for (long p = fs.largestPrimeFactor().longValueExact(); p >= 2; p = p == 2 ? 0 : Functions.PREV_PRIME.l(p)) {
        final int e = fs.getExponent(Z.valueOf(p));
        final int v = e ^ carry;
        if (v != 0) {
          res = res.multiply(Z.valueOf(p).pow(v));
        }
        // Invert the cumulative XOR by taking adjacent differences.
        carry = inverse ? e : v;
      }
      return res;
    });
  }
}
