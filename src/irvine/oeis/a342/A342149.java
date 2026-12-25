package irvine.oeis.a342;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A342149 Infinite square matrix A(m,n) = F(m+1) mod (n+1), m,n &gt;= 1, where F = Fibonacci = A000045, read by falling antidiagonals.
 * @author Gregory Morse
 */
public class A342149 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A342149() {
    super(1, 1, 1, -1, (m, n) -> Functions.FIBONACCI.z(Z.valueOf(m).add(1)).mod(Z.valueOf(n).add(1)));
  }
}
