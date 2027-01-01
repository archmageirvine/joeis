package irvine.oeis.a354;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005100;

/**
 * A354145 Deficient numbers that are neither prime powers nor semiprimes.
 * @author Gregory Morse
 */
public class A354145 extends FilterSequence {

  /** Construct the sequence. */
  public A354145() {
    super(1, new A005100(), n -> !n.equals(Z.ONE) && !Predicates.PRIME_POWER.is(n) && !Predicates.SEMIPRIME.is(n));
  }
}
