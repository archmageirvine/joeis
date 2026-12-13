package irvine.oeis.a398;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A398771 Number of connected labeled block graphs on 2n+1 vertices in which every vertex has even degree.
 * @author Gregory Morse
 */
public class A398771 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    // Lagrange inversion of R = x*exp(cosh(R)-1). Use EGF coefficients
    // of exp((2n+1)*(cosh(x)-1)) and its derivative recurrence.
    final long order = 2L * ++mN + 1;
    final List<Z> e = new ArrayList<>(mN + 1);
    e.add(Z.ONE);
    for (int j = 1; j <= mN; ++j) {
      Z sum = Z.ZERO;
      for (int k = 0; k < j; ++k) {
        sum = sum.add(Binomial.binomial(2L * j - 1, 2L * k).multiply(e.get(k)));
      }
      e.add(sum.multiply(order));
    }
    return e.get(mN).divide(order);
  }
}
