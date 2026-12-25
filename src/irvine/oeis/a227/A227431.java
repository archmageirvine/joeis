package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A227431 Fibonacci differences triangle, T(n,k), k&lt;=n, where column k holds the k-th difference of A000045, read by rows.
 * @author Gregory Morse
 */
public class A227431 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A227431() {
    super(1, 1, 1, (n, k) -> Functions.FIBONACCI.z(Z.valueOf(n).subtract(Z.TWO.multiply(k)).add(2)));
  }
}
