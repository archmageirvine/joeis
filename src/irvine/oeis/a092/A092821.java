package irvine.oeis.a092;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A092821 Table read by rows: T(n,k)= z (z') or product of z with its complex conjugate, with z=Sum[binomial[n,t] I^t, {t,0,k}].
 * @author Gregory Morse
 */
public class A092821 extends Triangle {

  /** Construct the sequence. */
  public A092821() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    Z re = Z.ZERO;
    Z im = Z.ZERO;
    for (int j = 0; j <= k; ++j) {
      final Z term = Functions.BINOMIAL.z(n, j).multiply((j & 2) == 0 ? 1 : -1);
      if ((j & 1) == 0) {
        re = re.add(term);
      } else {
        im = im.add(term);
      }
    }
    return re.square().add(im.square());
  }
}
