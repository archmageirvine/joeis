package irvine.oeis.a113;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PartialSumSequence;

/**
 * A113609 Number of prime powers q&lt;=n such that also q+2 is a prime power.
 * @author Gregory Morse
 */
public class A113609 extends PartialSumSequence {

  /** Construct the sequence. */
  public A113609() {
    super(1, new LambdaSequence(1, n -> (n == 1 || Predicates.PRIME_POWER.is(n)) && Predicates.PRIME_POWER.is(n + 2) ? Z.ONE : Z.ZERO));
  }
}
