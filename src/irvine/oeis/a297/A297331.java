package irvine.oeis.a297;

import irvine.math.z.Z;
import irvine.oeis.a000.A000122;
import irvine.oeis.triangle.PowerSeriesArray;

/**
 * A297331 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of (theta_3(q^(1/2))^k + theta_4(q^(1/2))^k)/2.
 * @author Gregory Morse
 */
public class A297331 extends PowerSeriesArray {

  /** Construct the sequence. */
  public A297331() {
    super(new A000122());
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    // Averaging theta_3 and theta_4 powers selects the even exponents.
    return super.matrixElement(2 * n, k);
  }
}
