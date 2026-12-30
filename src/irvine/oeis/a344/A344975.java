package irvine.oeis.a344;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;

/**
 * A344975 Numbers k such that A011772(k) divides A344875(k), but k is not a power of prime (in A000961).
 * @author Gregory Morse
 */
public class A344975 extends FilterSequence {

  /** Construct the sequence. */
  public A344975() {
    super(1, new A344974(), k -> !Z.ONE.equals(k) && !Predicates.PRIME_POWER.is(k));
  }
}
