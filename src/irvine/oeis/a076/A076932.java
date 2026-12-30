package irvine.oeis.a076;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A076932 Largest k such that n*k has n divisors, or 0 if there are no possibilities for k or infinitely many.
 * @author Gregory Morse
 */
public class A076932 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final FactorSequence fs = Jaguar.factor(++mN);
    if (!fs.isSquareFree()) {
      // Assign p^e to the divisor count at p. For e > 1, p^(e-1) >= e+1
      // except for 2^2, so a spare factor p can go to any fresh prime.
      // For 4 times a squarefree odd part, swap 4 and an odd q, using
      // q at 2 and 2 at q. Only 4 itself admits no such spare factor.
      return mN == 4 ? Z.TWO : Z.ZERO;
    }
    // Each prime must receive one factor. Pair the largest powers with
    // the largest primes, then divide out n.
    Z prod = Z.ONE;
    for (final Z p : fs.toZArray()) {
      prod = prod.multiply(p.pow(p.subtract(2)));
    }
    return prod;
  }
}
