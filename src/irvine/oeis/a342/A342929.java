package irvine.oeis.a342;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.a025.A025487;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A342929 Number of divisors of A025487(n), counting divisor multiplicity in A025487(n).
 * @author Gregory Morse
 */
public class A342929 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A342929() {
    super(new A025487(), A342929::count);
  }

  private static Z count(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final int[] exponents = Arrays.stream(fs.toZArray()).mapToInt(fs::getExponent).toArray();
    final int max = Arrays.stream(exponents).max().orElse(0);
    Z total = Z.ONE;
    // At level k, count each divisor d > 1 for which d^k divides n.
    for (int k = 1; k <= max; ++k) {
      Z divisors = Z.ONE;
      for (final int e : exponents) {
        divisors = divisors.multiply(e / k + 1L);
      }
      total = total.add(divisors.subtract(1));
    }
    return total;
  }
}
