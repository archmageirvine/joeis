package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.oeis.a241.A241956;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A353585 Square array T(n,k): row n lists the number of inequivalent matrices over Z/nZ, modulo permutations of rows and columns, of size r X c, 1 &lt;= r &lt;= c, c &gt;= 1.
 * @author Gregory Morse
 */
public class A353585 extends LambdaTriangle {

  /** Construct the sequence. */
  public A353585() {
    super(1, (n, k) -> {
      final int index = n - k + 1;
      final int c = (Functions.SQRT.i(8L * index - 7) + 1) / 2;
      return A241956.count(Math.toIntExact(index - (long) c * (c - 1) / 2), c, k + 1);
    });
  }
}
