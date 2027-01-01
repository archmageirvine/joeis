package irvine.oeis.a113;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A113607 An extended triangle of Eulerian coefficients A123125: f(x,n)=x^(n+1)+1+A123125(x,n).
 * @author Gregory Morse
 */
public class A113607 extends Triangle {

  /** Construct the sequence. */
  public A113607() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 1 && k == 0) {
      return Z.TWO;
    }
    return k == 0 || k == n ? Z.ONE : Functions.EULERIAN1.z(n - 1, k - 1);
  }
}
