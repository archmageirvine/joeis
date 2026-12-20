package irvine.oeis.a005;

import java.io.Serializable;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A005987 Number of symmetric plane partitions of n.
 * @author Sean A. Irvine
 */
public class A005987 extends EulerTransform implements Serializable {

  /** Construct the sequence. */
  public A005987() {
    super(0, 1);
  }

  @Override
  protected Z advance() {
    return (mN & 1) == 0 ? Z.valueOf(mN / 4) : Z.ONE;
  }
}
