package irvine.oeis.a368;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A368251 The number of nonsquarefree divisors of n that are powers of squarefree numbers (A072777).
 * @author Gregory Morse
 */
public class A368251 extends Sequence1 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    final FactorSequence fs = Jaguar.factor(mN);
    final Z[] primes = fs.toZArray();
    Z total = Z.ZERO;
    for (int k = 2; true; ++k) {
      int available = 0;
      for (final Z p : primes) {
        if (fs.getExponent(p) >= k) {
          ++available;
        }
      }
      if (available == 0) {
        return total;
      }
      total = total.add(Z.ONE.shiftLeft(available).subtract(1));
    }
  }
}
