package irvine.oeis.a392;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A392001 Numbers k such that k + 1 is not a power of an odd prime and 2*k + 1 is not a prime power.
 * @author Gregory Morse
 */
public class A392001 extends FilterSequence {

  /** Construct the sequence. */
  public A392001() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (n.isOdd() || (!Predicates.PRIME_POWER.is(n.add(1)))) && (!Predicates.PRIME_POWER.is(n.multiply(2)
        .add(1))));
  }
}
