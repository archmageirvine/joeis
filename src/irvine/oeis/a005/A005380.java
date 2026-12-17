package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A005380 Expansion of 1 / Product_{k&gt;=1} (1-x^k)^(k+1).
 * @author Sean A. Irvine
 */
public class A005380 extends EulerTransform {

  /** Construct the sequence. */
  public A005380() {
    super(0, 1);
  }

  @Override
  protected Z advance() {
    return Z.valueOf(mN + 1L);
  }
}
