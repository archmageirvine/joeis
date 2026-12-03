package irvine.oeis.a329;

import irvine.factor.util.PrimorialFactors;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A329617 Product of distinct exponents of prime factors of A108951(n).
 * @author Gregory Morse
 */
public class A329617 extends LambdaSequence {

  /** Construct the sequence. */
  public A329617() {
    super(1, A329617::compute);
  }

  private static Z compute(final long n) {
    Z result = Z.ONE;
    for (final long e : PrimorialFactors.inflatedExponents(Z.valueOf(n))) {
      result = result.multiply(e);
    }
    return result;
  }
}
