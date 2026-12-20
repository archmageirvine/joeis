package irvine.oeis.a008;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A008641 Number of partitions of n into at most 12 parts.
 * @author Sean A. Irvine
 */
public class A008641 extends EulerTransform {

  /** Construct the sequence. */
  public A008641() {
    super(0, 1);
  }

  protected int parts() {
    return 12;
  }

  @Override
  protected Z advance() {
    return mN <= parts() ? Z.ONE : Z.ZERO;
  }
}
