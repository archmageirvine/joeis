package irvine.oeis.a176;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a060.A060187;
import irvine.oeis.triangle.Triangle;

/**
 * A176467 A symmetrical triangle:q=2;c(n,q)=Product[1 - q^i, {i, 1, n}];t(n,m,q)=A060187(n,m)-c(n,q)/(c(m,q)*c(n-m,q))+1.
 * @author Gregory Morse
 */
public class A176467 extends Triangle {

  private final A060187 mB = new A060187();
  private final int mQ;

  /**
   * Construct the triangle.
   * @param q base of the Gaussian binomial
   */
  protected A176467(final int q) {
    mQ = q;
  }

  /** Construct the sequence. */
  public A176467() {
    this(2);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mB.a(n + 1, k + 1).subtract(Binomial.gaussianBinomial(n, k, mQ)).add(1);
  }
}
