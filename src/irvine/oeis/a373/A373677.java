package irvine.oeis.a373;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A373677 Last element of each maximal run of non-prime-powers.
 * @author Gregory Morse
 */
public class A373677 extends FilterSequence {

  /** Construct the sequence. */
  public A373677() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> (!Predicates.PRIME_POWER.is(n)) && Predicates.PRIME_POWER.is(n.add(1)));
  }
}
