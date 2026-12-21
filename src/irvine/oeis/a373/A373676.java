package irvine.oeis.a373;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A373676 First element of each maximal run of non-prime-powers.
 * @author Gregory Morse
 */
public class A373676 extends FilterSequence {

  /** Construct the sequence. */
  public A373676() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.equals(Z.valueOf(1)) || ((!Predicates.PRIME_POWER.is(n)) && Predicates.PRIME_POWER.is(n
        .subtract(1))));
  }
}
