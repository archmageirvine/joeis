package irvine.oeis.a341;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A341355 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(1) = 1 and for n &gt; 1, f(n) = [A341353(n), A341353(2*n)].
 * @author Gregory Morse
 */
public class A341355 extends RestrictedGrowthTransformSequence {

  // Build A156552 by appending one run of ones per distinct prime.
  private static Z encode(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    Z result = Z.ZERO;
    int bits = 0;
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      result = result.add(Z.ONE.shiftLeft(e).subtract(1).shiftLeft(bits + Functions.PRIME_PI.i(p) - 1));
      bits += e;
    }
    return result;
  }

  /** Construct the sequence. */
  public A341355() {
    // A156552(2n) = 2*A156552(n)+1, so at most one valuation is positive.
    // Their difference therefore determines the pair. Keep n=1 separate.
    super(1, new LambdaSequence(2, n -> {
      final Z x = encode(n);
      return Functions.VALUATION.z(x, Z.THREE).subtract(Functions.VALUATION.z(x.multiply2().add(1), Z.THREE)).multiply2();
    }).prepend(1));
  }
}
