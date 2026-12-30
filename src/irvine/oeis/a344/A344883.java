package irvine.oeis.a344;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;

/**
 * A344883 Numbers k, not a power of prime, such that for all their proper divisors d A011772(d) &lt; A011772(k).
 * @author Gregory Morse
 */
public class A344883 extends FilterSequence {

  /** Construct the sequence. */
  public A344883() {
    super(1, new A344881(), k -> !Z.ONE.equals(k) && !Predicates.PRIME_POWER.is(k));
  }
}
