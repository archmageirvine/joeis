package irvine.oeis.a091;

import irvine.factor.prime.PrimeCountSieve;
import irvine.math.polynomial.IrreduciblePolynomials;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A091231 How many more primes than irreducible GF(2)[X] polynomials there are in range [0,2^n].
 * @author Gregory Morse
 */
public class A091231 extends Sequence0 {

  /** Construct the sequence. */
  public A091231() {
    super();
  }

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN <= 1) {
      return Z.ZERO;
    }
    return Z.valueOf(PrimeCountSieve.count(Z.ONE.shiftLeft(mN).longValueExact()))
      .subtract(IrreduciblePolynomials.cumulativeCount(mN - 1)).subtract(1);
  }
}
