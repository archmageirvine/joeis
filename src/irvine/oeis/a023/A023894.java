package irvine.oeis.a023;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A023894 Number of partitions of n into prime power parts (1 excluded).
 * @author Sean A. Irvine
 */
public class A023894 extends EulerTransform {

  /** Construct the sequence. */
  public A023894() {
    super(0, 1);
  }

  @Override
  protected Z advance() {
    return Functions.OMEGA.i(mN) == 1 ? Z.ONE : Z.ZERO;
  }
}
