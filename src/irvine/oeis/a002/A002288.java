package irvine.oeis.a002;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A002288 G.f.: q * Product_{m&gt;=1} (1-q^m)^8*(1-q^2m)^8.
 * @author Sean A. Irvine
 */
public class A002288 extends EulerTransform {

  /** Construct the sequence. */
  public A002288() {
    this(0);
  }

  protected A002288(final int offset) {
    super(offset);
    mPreTerms = new Z[] {Z.ZERO, Z.ONE};
  }

  @Override
  protected Z advance() {
    return Z.valueOf((mN & 1) == 0 ? -16 : -8);
  }
}
