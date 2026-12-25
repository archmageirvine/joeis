package irvine.oeis.a212;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A212349 Sequence of coefficients of x in marked mesh pattern generating function Q_{n,132}^(-,0,3,0)(x).
 * @author Gregory Morse
 */
public class A212349 extends CachedSequence {

  /** Construct the sequence. */
  public A212349() {
    super(4, Integer.class, (self, n) -> {
      // The denominator (1-x-x^2-2*x^3)^2 gives this finite recurrence.
      final int[] coefficients = {2, 1, 2, -5, -4, -4};
      Z total = Functions.CATALAN.z(n - 1);
      for (int j = 0; j < coefficients.length && n - j > 4; ++j) {
        total = total.add(self.a(n - j - 1).multiply(coefficients[j]));
      }
      return total;
    });
  }
}
