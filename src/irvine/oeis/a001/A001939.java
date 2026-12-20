package irvine.oeis.a001;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A001939 Expansion of (psi(-x) / phi(-x))^5 in powers of x where phi(), psi() are Ramanujan theta functions.
 * @author Sean A. Irvine
 */
public class A001939 extends EulerTransform {

  /** Construct the sequence. */
  public A001939() {
    super(0, 1);
  }

  protected int power() {
    return 5;
  }

  @Override
  protected Z advance() {
    return (mN & 3) == 0 ? Z.ZERO : Z.valueOf(power());
  }
}
