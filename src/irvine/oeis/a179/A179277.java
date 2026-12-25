package irvine.oeis.a179;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A179277 A(x) = C(x) * C(x^2) * C(x^4) * C(x^8) *...; C = Catalan, A000108.
 * @author Gregory Morse
 */
public class A179277 extends CachedSequence {

  /** Construct the sequence. */
  public A179277() {
    super(0, Integer.class, (self, n) -> {
      if (n == 0) {
        return Z.ONE;
      }
      Z sum = Z.ZERO;
      for (int k = 0; k <= n / 2; ++k) {
        sum = sum.add(self.a(k).multiply(Functions.CATALAN.z(n - 2L * k)));
      }
      return sum;
    });
  }
}
