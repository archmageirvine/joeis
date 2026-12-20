package irvine.oeis.a002;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A002100 a(n) = number of partitions of n into semiprimes (more precisely, number of ways of writing n as a sum of products of 2 distinct primes).
 * @author Sean A. Irvine
 */
public class A002100 extends EulerTransform {

  /** Construct the sequence. */
  public A002100() {
    super(1);
  }

  @Override
  protected Z advance() {
    return Predicates.SEMIPRIME.is(mN) && !Predicates.SQUARE.is(mN) ? Z.ONE : Z.ZERO;
  }
}
