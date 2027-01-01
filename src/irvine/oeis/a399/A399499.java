package irvine.oeis.a399;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A399499 allocated for Alejandro Espinoza Quispe.
 * @author Sean A. Irvine
 */
public class A399499 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A399499() {
    super(1, 1, 2, m -> {
      if (m < 5) {
        return false;
      }
      for (final Z d : Jaguar.factor(m + 1).divisors()) {
        final long u = d.longValue();
        if (u >= 2 && (m + 1) >= 2 * u && Functions.GCD.l(u + 1, (m + 1) / u + 1) == 1) {
          return true;
        }
      }
      return false;
    });
  }
}
