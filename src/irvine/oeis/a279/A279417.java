package irvine.oeis.a279;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A279417 Triangle read by rows: T(n,k), n &gt;= k &gt;= 1, is the number of grid points on or below the diagonal of an n X k grid.
 * @author Gregory Morse
 */
public class A279417 extends LambdaTriangle {

  /** Construct the sequence. */
  public A279417() {
    super(1, 1, 1, (n, k) -> Z.valueOf(((long) n * k + (Functions.GCD.l(n - 1, k - 1) + 1)) / 2));
  }
}
