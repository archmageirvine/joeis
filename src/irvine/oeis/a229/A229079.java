package irvine.oeis.a229;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A229079 Number A(n,k) of ascending runs in {1,...,k}^n; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A229079 extends BaseTriangle {

  /** Construct the sequence. */
  public A229079() {
    super(0, 0, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    final Z alphabet = Z.valueOf(n - k);
    // Each nonempty word starts a run; each weak descent starts another.
    return k == 0 ? Z.ZERO : alphabet.pow(k - 1).multiply(alphabet.multiply2().add(alphabet.add(1).multiply(k - 1))).divide2();
  }
}
