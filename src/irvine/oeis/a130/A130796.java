package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A130796 Primes p such that nextprime(p)-p is not power of 2.
 * @author Gregory Morse
 */
public class A130796 extends FilterSequence {

  /** Construct the sequence. */
  public A130796() {
    super(1, new A000040(), p -> !Predicates.POWER_OF_TWO.is(Functions.NEXT_PRIME.z(p).subtract(p)));
  }
}
