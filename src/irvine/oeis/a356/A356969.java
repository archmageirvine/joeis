package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A356969 A(n, k) is the sum of the terms in common in the dual Zeckendorf representations of n and of k; square array A(n, k) read by antidiagonals, n, k &gt;= 0.
 * @author Gregory Morse
 */
public class A356969 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A356969() {
    super(0, 0, 0, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return Zeckendorf.decode(Zeckendorf.dual(Z.valueOf(n)).and(Zeckendorf.dual(Z.valueOf(k))));
  }
}
