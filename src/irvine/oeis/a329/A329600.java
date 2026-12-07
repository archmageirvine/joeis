package irvine.oeis.a329;

import irvine.factor.prime.Fast;
import irvine.factor.util.PrimorialFactors;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A329600 Smallest number with the same set of distinct prime exponents as A108951(n).
 * @author Gregory Morse
 */
public class A329600 extends LambdaSequence {

  /** Construct the sequence. */
  public A329600() {
    super(1, A329600::compute);
  }

  private static Z compute(final long n) {
    final Fast prime = new Fast();
    Z p = Z.TWO;
    Z result = Z.ONE;
    for (final long e : PrimorialFactors.inflatedExponents(Z.valueOf(n))) {
      result = result.multiply(p.pow(e));
      p = prime.nextPrime(p);
    }
    return result;
  }
}
