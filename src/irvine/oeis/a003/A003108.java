package irvine.oeis.a003;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A003108 Number of partitions of n into cubes.
 * @author Sean A. Irvine
 */
public class A003108 extends EulerTransform {

  /** Construct the sequence. */
  public A003108() {
    super(0, 1);
  }

  @Override
  protected Z advance() {
    return Predicates.CUBE.is(mN) ? Z.ONE : Z.ZERO;
  }
}
