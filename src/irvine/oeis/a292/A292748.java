package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A292748 Number of 4-good trees with n nodes.
 * @author Sean A. Irvine
 */
public class A292748 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A292748() {
    super(0, 1, 1, "reversion(x-x^2/2+x^3/6-x^4/24)");
  }

  @Override
  public Z a(final long n) {
    return super.a(n).abs();
  }
}
