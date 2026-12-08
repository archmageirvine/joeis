package irvine.oeis.a352;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A352172 a(n) is the product of the cubes of the nonzero digits of n.
 * @author Gregory Morse
 */
public class A352172 extends LambdaSequence {

  /** Construct the sequence. */
  public A352172() {
    super(1, n -> cubeProduct(Z.valueOf(n)));
  }
  private static Z cubeProduct(final Z n) {
    return Functions.DIGIT_NZ_PRODUCT.z(10, n).pow(3);
  }

  // Only test the prescribed number of steps; no convergence assumption is needed.
  static boolean reachesOne(final Z n, final int steps) {
    Z x = n;
    for (int k = 0; k < steps; ++k) {
      if (x.isOne()) {
        return false;
      }
      x = cubeProduct(x);
    }
    return x.isOne();
  }

}
