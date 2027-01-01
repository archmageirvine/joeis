package irvine.oeis.a383;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a064.A064413;

/**
 * A383295 Positions of proper prime powers (A246547) in EKG-sequence.
 * @author Gregory Morse
 */
public class A383295 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A383295() {
    super(1, 1, new A064413(), Predicates.NONTRIVIAL_PRIME_POWER::is);
  }
}
