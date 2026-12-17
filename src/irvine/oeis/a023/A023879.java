package irvine.oeis.a023;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A023879 Number of partitions in expanding space.
 * @author Sean A. Irvine
 */
public class A023879 extends EulerTransform {

  /** Construct the sequence. */
  public A023879() {
    super(0, 1);
  }

  @Override
  protected Z advance() {
    return Z.valueOf(mN).pow(mN - 1);
  }
}
