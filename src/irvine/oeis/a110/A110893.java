package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A110893 Numbers with a semiprime number of prime divisors (counted with multiplicity).
 * @author Gregory Morse
 */
public class A110893 extends FilterSequence {

  /** Construct the sequence. */
  public A110893() {
    super(1, new A000027(), n -> Predicates.SEMIPRIME.is(Functions.BIG_OMEGA.z(n)));
  }
}
