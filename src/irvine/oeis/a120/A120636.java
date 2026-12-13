package irvine.oeis.a120;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A120636 a(1) = 1. Replace each prime power in the prime factorization of n with the next lower prime power.
 * @author Gregory Morse
 */
public class A120636 extends MultiplicativeSequence {

  private static Z previousPrimePower(final Z p, final int e) {
    Z q = p.pow(e).subtract(1);
    while (!q.isOne() && !Predicates.PRIME_POWER.is(q)) {
      q = q.subtract(1);
    }
    return q;
  }

  /** Construct the sequence. */
  public A120636() {
    super(1, A120636::previousPrimePower);
  }
}
