package irvine.oeis.a336;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A336423 Number of strict chains of divisors from n to 1 using terms of A130091 (numbers with distinct prime multiplicities).
 * @author Gregory Morse
 */
public class A336423 extends LambdaSequence {

  /** Construct the sequence. */
  public A336423() {
    super(1, n -> Predicates.DISTINCT_EXPONENTS.is(n) ? A336571.count(n, false) : Z.ZERO);
  }
}
