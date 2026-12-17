package irvine.oeis.a003;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A003293 Number of planar partitions of n decreasing across rows.
 * @author Sean A. Irvine
 */
public class A003293 extends EulerTransform {

  /** Construct the sequence. */
  public A003293() {
    super(0, 1);
  }

  @Override
  protected Z advance() {
    return Z.valueOf((mN + 1L) / 2);
  }
}
