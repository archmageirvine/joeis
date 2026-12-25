package irvine.oeis.a222;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A222946 Triangle for hypotenuses of primitive Pythagorean triangles.
 * @author Gregory Morse
 */
public class A222946 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A222946() {
    super(2, 2, 1, (n, m) -> {
      if (((n + m) & 1) == 0 || !Functions.GCD.z(n, m).isOne()) {
        return Z.ZERO;
      }
      return Z.valueOf(n).square().add(Z.valueOf(m).square());
    });
  }
}
