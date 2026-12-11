package irvine.oeis.a353;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.RunRestrictedCompositions;

/**
 * A353401 Number of integer compositions of n with all prime run-lengths.
 * @author Gregory Morse
 */
public class A353401 extends RunRestrictedCompositions {

  /** Construct the sequence. */
  public A353401() {
    super(0, (p, k) -> Predicates.PRIME.is(k) ? Z.ONE : Z.ZERO);
  }
}
