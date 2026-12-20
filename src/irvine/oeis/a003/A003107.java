package irvine.oeis.a003;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A003107 Number of partitions of n into Fibonacci parts (with a single type of 1).
 * @author Sean A. Irvine
 */
public class A003107 extends EulerTransform {

  /** Construct the sequence. */
  public A003107() {
    super(0, 1);
  }

  @Override
  protected Z advance() {
    return Predicates.FIBONACCI.is(mN) ? Z.ONE : Z.ZERO;
  }
}
