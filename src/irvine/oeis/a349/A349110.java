package irvine.oeis.a349;

import irvine.factor.util.PowerfulNumberUtils;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A349110 Powerful numbers (A001694) whose sum of aliquot powerful divisors (including 1) is larger than 1 and is also powerful.
 * also powerful.
 * @author Gregory Morse
 */
public class A349110 extends FilterSequence {

  /** Construct the sequence. */
  public A349110() {
    super(1, new A001694(), n -> {
      final Z sum = PowerfulNumberUtils.sumDivisors(n).subtract(n);
      return sum.compareTo(Z.ONE) > 0 && Predicates.SQUAREFUL.is(sum);
    });
  }
}
