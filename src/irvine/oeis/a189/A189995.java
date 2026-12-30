package irvine.oeis.a189;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A189995 The order b_{4n-1} of the cyclic group S_{4n-1}^{bp} of oriented diffeomorphism classes of smooth homotopy (4n-1)-spheres that bound parallelizable manifolds, for n &gt; 1.
 * @author Gregory Morse
 */
public class A189995 extends Sequence2 {

  private int mN = 1;

  @Override
  public Z next() {
    final int n = ++mN;
    return Functions.BERNOULLI.q(2L * n).multiply(4).divide(n).num().abs()
      .multiply(Z.ONE.shiftLeft(2L * n - 1).subtract(1)).shiftLeft(2L * n - 2);
  }
}
