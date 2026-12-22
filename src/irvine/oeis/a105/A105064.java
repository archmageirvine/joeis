package irvine.oeis.a105;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A105064 Triangle, read by rows, T(n, k) = T(n, k-1) + (k+1)*n!, T(n, 0) = 1.
 * @author Gregory Morse
 */
public class A105064 extends Triangle {

  /** Construct the sequence. */
  public A105064() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return Z.valueOf(k).equals(Z.ZERO) ? Z.ONE : get(Math.toIntExact(n), Math.toIntExact(Z.valueOf(k)
      .subtract(1).longValueExact())).add(Z.valueOf(k).add(1).multiply(Functions.FACTORIAL.z(n)));
  }
}
