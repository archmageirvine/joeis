package irvine.oeis.a002;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A002095 Number of partitions of n into nonprime parts.
 * @author Sean A. Irvine
 */
public class A002095 extends EulerTransform {

  /** Construct the sequence. */
  public A002095() {
    super(0, 1);
  }

  @Override
  protected Z advance() {
    return !Predicates.PRIME.is(mN) ? Z.ONE : Z.ZERO;
  }
}
