package irvine.oeis.transform;

import java.util.function.Function;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;

/**
 * Random-access Dirichlet inverse for a function with f(1)=1.
 * @author Gregory Morse
 */
public class DirichletInverseFunction extends CachedSequence {

  /**
   * Construct the inverse.
   * @param f forward arithmetic function
   */
  public DirichletInverseFunction(final Function<Z, Z> f) {
    super(1, (self, n) -> inverse(self, f, n));
  }

  private static Z inverse(final DirectSequence self, final Function<Z, Z> f, final Z n) {
    if (n.isOne()) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!d.isOne()) {
        total = total.subtract(f.apply(d).multiply(self.a(n.divide(d))));
      }
    }
    return total;
  }
}
