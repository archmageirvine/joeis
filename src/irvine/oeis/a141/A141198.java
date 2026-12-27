package irvine.oeis.a141;

import irvine.math.predicate.Predicates;
import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A141198 a(n) is the number of divisors of n that are each one more than a power of a prime.
 * @author Gregory Morse
 */
public class A141198 extends LambdaSequence {

  /** Construct the sequence. */
  public A141198() {
    super(1, n -> Integers.SINGLETON.countdiv(n, d -> d == 2 || (d > 2 && Predicates.PRIME_POWER.is(d - 1))));
  }
}
