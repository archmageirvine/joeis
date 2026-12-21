package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A355161 Primes p such that p - prevprime(p) is not a power of 2.
 * @author Gregory Morse
 */
public class A355161 extends FilterSequence {

  /** Construct the sequence. */
  public A355161() {
    super(1, new A000040(), p -> !p.equals(Z.TWO) && !Predicates.POWER_OF_TWO.is(p.subtract(Functions.PREV_PRIME.z(p))));
  }
}
