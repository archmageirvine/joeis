package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.a014.A014535;
import irvine.oeis.transform.EulerTransform;

/**
 * A058518 Number of forests of B-trees of order 3 with n labeled leaves.
 * @author Sean A. Irvine
 */
public class A058518 extends EulerTransform {

  private final A014535 mTrees = new A014535();

  /** Construct the sequence. */
  public A058518() {
    super(0, 1);
  }

  @Override
  protected Z advance() {
    // Replace each factor (1 + x^k) by (1 - x^(2k))/(1 - x^k).
    final Z t = mTrees.a(mN);
    return (mN & 1) == 0 ? t.subtract(mTrees.a(mN / 2)) : t;
  }
}
