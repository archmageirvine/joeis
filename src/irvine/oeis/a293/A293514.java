package irvine.oeis.a293;

import java.util.function.LongFunction;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A293514 a(n) = Product_{d|n, d&gt;1} prime(A286561(n,d)), where A286561(n,d) gives the highest exponent of d dividing n.
 * @author Gregory Morse
 */
public class A293514 extends LambdaSequence {

  /**
   * Construct the product over divisors of a given function of n.
   * @param source number whose divisors are used
   * @param shift amount subtracted from the valuation
   */
  protected A293514(final LongFunction<Z> source, final int shift) {
    super(1, n -> {
      Z product = Z.ONE;
      // Only divisors common to n and the source can contribute.
      for (final Z d : Jaguar.factor(source.apply(n).gcd(Z.valueOf(n))).divisors()) {
        if (!d.isOne()) {
          final int k = Functions.VALUATION.i(n, d.longValueExact()) - shift;
          if (k > 0) {
            product = product.multiply(Functions.PRIME.z(k));
          }
        }
      }
      return product;
    });
  }

  /** Construct the sequence. */
  public A293514() {
    this(Z::valueOf, 0);
  }
}
