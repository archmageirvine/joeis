package irvine.oeis.a342;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A342148 Infinite square matrix A(m,n) = F(m) mod n, m,n &gt;= 1, where F = Fibonacci = A000045, read by falling antidiagonals.
 * @author Gregory Morse
 */
public class A342148 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A342148() {
    super(1, 1, 1, -1, (m, n) -> Functions.FIBONACCI.z(m).mod(Z.valueOf(n)));
  }
}
