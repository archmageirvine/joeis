package irvine.oeis.a365;

import irvine.math.z.Z;
import irvine.oeis.recur.FractionalFactorialRatioSequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A365025 Square array read by antidiagonals: T(n, k) := (k/2)!/k! * ((2*n+1)*k)! * ((2*n+1/2)*k)! / ( (n*k)!^2 * ((n+1/2)*k)!^2 ) for n, k &gt;= 0.
 * @author Gregory Morse
 */
public class A365025 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A365025() {
    super(0, 0, 1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return FractionalFactorialRatioSequence.ratio(k, 2,
      new long[] {1, 4L * n + 2, 4L * n + 1},
      new long[] {2, 2L * n, 2L * n, 2L * n + 1, 2L * n + 1});
  }
}
