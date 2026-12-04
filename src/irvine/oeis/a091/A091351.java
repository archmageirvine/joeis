package irvine.oeis.a091;

import irvine.math.z.Z;
import irvine.oeis.triangle.PowerColumnRecurrenceTriangle;

/**
 * A091351 Triangle T, read by rows, such that T(n,k) equals the (n-k)-th row sum of T^k, where T^k is the k-th power of T as a lower triangular matrix.
 * @author Gregory Morse
 */
public class A091351 extends PowerColumnRecurrenceTriangle {

  @Override
  protected Z leadingTerm(final int n, final Z[] row) {
    return Z.ONE;
  }
}
