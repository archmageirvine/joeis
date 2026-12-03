package irvine.oeis.a091;

import irvine.math.z.Z;
import irvine.oeis.triangle.PowerColumnRecurrenceTriangle;

/**
 * A091351 Triangle T with T(n,k) equal to row n-k's sum in the kth power of T.
 * @author Gregory Morse
 */
public class A091351 extends PowerColumnRecurrenceTriangle {

  @Override
  protected Z leadingTerm(final int n, final Z[] row) {
    return Z.ONE;
  }
}
