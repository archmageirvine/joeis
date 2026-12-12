package irvine.oeis.a353;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check the greedy assignments against direct scans of successive multiples.
 * @author Gregory Morse
 */
public class DistinctExponentMultipliersTest extends TestCase {

  private boolean distinct(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Set<Integer> exponents = new HashSet<>();
    for (final Z p : fs.toZArray()) {
      if (!exponents.add(fs.getExponent(p))) {
        return false;
      }
    }
    return true;
  }

  public void testLeastMultipliers() {
    for (long n = 1; n <= 300; ++n) {
      long k = 1;
      while (!distinct(n * k)) {
        ++k;
      }
      assertEquals(Z.valueOf(k), A353693.multiplier(Z.valueOf(n)));
    }
  }
}
