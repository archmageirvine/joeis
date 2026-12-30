package irvine.oeis.a344;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;

/**
 * A344978 Numbers k such that A011772(k) is equal to A344878(k), but k is not a power of prime.
 * @author Gregory Morse
 */
public class A344978 extends FilterSequence {

  /** Construct the sequence. */
  public A344978() {
    super(1, new A344979(), k -> !Z.ONE.equals(k) && !Predicates.PRIME_POWER.is(k));
  }
}
