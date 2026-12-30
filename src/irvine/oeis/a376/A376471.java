package irvine.oeis.a376;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A376471 Lexicographically earliest strictly increasing sequence of numbers whose partial products are all exponentially 2^n-numbers (A138302).
 * @author Gregory Morse
 */
public class A376471 extends Sequence1 {

  private final Map<Z, Integer> mExponents = new HashMap<>();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final FactorSequence fs = Jaguar.factor(++mN);
      final Z[] primes = fs.toZArray();
      boolean ok = true;
      for (final Z p : primes) {
        if (Integer.bitCount(mExponents.getOrDefault(p, 0) + fs.getExponent(p)) != 1) {
          ok = false;
          break;
        }
      }
      if (ok) {
        for (final Z p : primes) {
          mExponents.merge(p, fs.getExponent(p), Integer::sum);
        }
        return Z.valueOf(mN);
      }
    }
  }
}
