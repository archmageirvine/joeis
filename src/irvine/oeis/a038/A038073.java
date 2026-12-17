package irvine.oeis.a038;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A038073 Shifts left under Weigh transform.
 * @author Sean A. Irvine
 */
public class A038073 extends EulerTransform {

  /** Construct the sequence. */
  public A038073() {
    super(1, -1);
  }

  protected Z term(final int n) {
    return n == 1 ? Z.NEG_ONE : mBs.get(n - 1);
  }

  @Override
  protected Z advance() {
    // Write each weigh factor 1+x^k as (1-x^(2k))/(1-x^k).
    return (mN & 1) == 1 ? term(mN) : term(mN).subtract(term(mN / 2));
  }
}
