package irvine.oeis.a279;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A279416 Triangle read by rows: T(n,k), n &gt;= k &gt;= 1, is the number of grid points below the diagonal of an n X k grid.
 * @author Gregory Morse
 */
public class A279416 extends LambdaTriangle {

  /** Construct the sequence. */
  public A279416() {
    super(1, 1, 1, (n, k) -> Z.valueOf(((long) n * k - (Functions.GCD.l(n - 1, k - 1) + 1)) / 2));
  }
}
