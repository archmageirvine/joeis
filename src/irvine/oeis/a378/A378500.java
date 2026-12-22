package irvine.oeis.a378;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A378500 a(1) = 2, then a(n) = a(n-1) - 2 for n even, a(n) = a(n-1) + 3 for n an odd prime or odd prime power, and a(n) = a(n-1) + 2 otherwise.
 * @author Gregory Morse
 */
public class A378500 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A378500() {
    super(1, 1, 0, 2);
  }

  @Override
  protected Z compute(final int n) {
    return a(n - 1).add((n & 1) == 0 ? -2 : Predicates.PRIME_POWER.is(Z.valueOf(n)) ? 3 : 2);
  }
}
