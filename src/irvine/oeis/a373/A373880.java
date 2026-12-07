package irvine.oeis.a373;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A373880 Number of earlier terms sharing a prime factor with A373390(n).
 * @author Gregory Morse
 */
public class A373880 extends Sequence1 {

  private final A373390 mA = new A373390();
  private final Map<Z, Z> mDivisible = new HashMap<>();

  private Z count(final Z[] primes, final int start, final Z product) {
    Z total = Z.ZERO;
    for (int j = start; j < primes.length; ++j) {
      final Z d = product.multiply(primes[j]);
      total = total.add(mDivisible.getOrDefault(d, Z.ZERO)).subtract(count(primes, j + 1, d));
      mDivisible.merge(d, Z.ONE, Z::add);
    }
    return total;
  }

  @Override
  public Z next() {
    // Adjacent terms are coprime, so the preceding term contributes zero.
    return count(Jaguar.factor(mA.next()).toZArray(), 0, Z.ONE);
  }
}
