package irvine.oeis.a302;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000961;

/**
 * A302601 Numbers that are powers of a prime number whose prime index is also a prime power (not including 1).
 * @author Gregory Morse
 */
public class A302601 extends FilterSequence {

  /** Construct the sequence. */
  public A302601() {
    super(1, new A000961(), k -> k.isOne() || Predicates.PRIME_POWER.is(Functions.PRIME_PI.z(Functions.LPF.z(k))));
  }
}
