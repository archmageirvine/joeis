package irvine.oeis.a198;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A198789 Array T(n,k) read by antidiagonals: Last survivor positions in Josephus problem for n numbers and a count of k, n &gt;= 1, k &gt;= 1.
 * @author Gregory Morse
 */
public class A198789 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A198789() {
    super(1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return Z.valueOf(Josephus.eliminated(n, n, j -> k));
  }
}
