package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A130405 Triangle where g.f. of row n = Product_{i=0..n} [F(i+1) + F(i)*x] for n&gt;=0, where F(i) = A000045(i) is the i-th Fibonacci number.
 * @author Gregory Morse
 */
public class A130405 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return n == 0 ? Z.ONE : get(n - 1, k).multiply(Functions.FIBONACCI.z(n + 1))
      .add(get(n - 1, k - 1).multiply(Functions.FIBONACCI.z(n)));
  }
}
