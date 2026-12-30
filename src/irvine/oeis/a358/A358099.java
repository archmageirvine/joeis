package irvine.oeis.a358;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A358099 a(n) is the number of divisors of n whose digits are in strictly decreasing order (A009995).
 * @author Gregory Morse
 */
public class A358099 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A358099() {
    super(1, Z.ZERO, Z::add, (n, d) -> Predicates.DIGIT_NONINCREASING.is(d) && Predicates.DISTINCT_DIGITS.is(10, d) ? Z.ONE : Z.ZERO);
  }
}
