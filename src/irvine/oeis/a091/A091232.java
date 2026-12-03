package irvine.oeis.a091;

import irvine.factor.prime.PrimeCountSieve;
import irvine.math.polynomial.IrreduciblePolynomials;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A091232 How many more primes than irreducible GF(2)[X] polynomials there are in range [2^n,2^(n+1)].
 * @author Gregory Morse
 */
public class A091232 extends Sequence0 {

  /** Construct the sequence. */
  public A091232() {
    super();
  }

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN <= 1) {
      return Z.ZERO;
    }
    return Z.valueOf(PrimeCountSieve.count(Z.ONE.shiftLeft(mN + 1L).longValueExact())
      - PrimeCountSieve.count(Z.ONE.shiftLeft(mN).longValueExact()))
      .subtract(IrreduciblePolynomials.count(mN));
  }
}
