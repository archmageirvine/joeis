package irvine.oeis.a361;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a129.A129912;

/**
 * A361376 Rewrite A129912(n), a product of distinct primorials P(i) = A002110(i) instead as a sum of powers 2^(i-1).
 * @author Gregory Morse
 */
public class A361376 extends Sequence1 {

  private final Sequence mProducts = new A129912();

  @Override
  public Z next() {
    final FactorSequence fs = Jaguar.factor(mProducts.next());
    final Z[] primes = fs.toZArray();
    Arrays.sort(primes);
    Z result = Z.ZERO;
    int last = 0;
    for (int k = primes.length - 1; k >= 0; --k) {
      final int e = fs.getExponent(primes[k]);
      if (e > last) {
        result = result.add(Z.ONE.shiftLeft(k));
      }
      last = e;
    }
    return result;
  }
}
