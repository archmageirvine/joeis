package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A334348 The terms in the Zeckendorf representation of T(n, k) correspond to the terms in common in the Zeckendorf representations of n and of k; square array T(n, k) read by antidiagonals, n, k &gt;= 0.
 * @author Gregory Morse
 */
public class A334348 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A334348() {
    super(0, 0, 0, -1);
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    return Zeckendorf.decode(Zeckendorf.encode(Z.valueOf(i)).and(Zeckendorf.encode(Z.valueOf(j))));
  }
}
