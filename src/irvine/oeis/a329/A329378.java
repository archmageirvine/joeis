package irvine.oeis.a329;

import irvine.factor.util.PrimorialFactors;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A329378 Least common multiple of exponents of prime factors of A108951(n), where A108951 is fully multiplicative with a(prime(i)) = prime(i)# = Product_{i=1..i} A000040(i).
 * @author Gregory Morse
 */
public class A329378 extends LambdaSequence {

  /** Construct the sequence. */
  public A329378() {
    super(1, A329378::compute);
  }

  private static Z compute(final long n) {
    Z result = Z.ONE;
    for (final long e : PrimorialFactors.inflatedExponents(Z.valueOf(n))) {
      result = result.lcm(e);
    }
    return result;
  }
}
