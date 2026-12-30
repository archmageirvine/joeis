package irvine.oeis.a104;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A104559
 * @author Gregory Morse
 */
public class A104559 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    final int i = k / 2;
    final int j = k - i;
    return Binomial.binomial(n - i, j).multiply(Binomial.binomial(n - j, i));
  }
}
