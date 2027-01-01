package irvine.oeis.a117;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A117243 Chen numbers which are also twin primes.
 * @author Gregory Morse
 */
public class A117243 extends FilterSequence {

  /** Construct the sequence. */
  public A117243() {
    super(1, new A000040(), k -> k.add(2).isProbablePrime() || (k.subtract(2).isProbablePrime() && Predicates.SEMIPRIME.is(k.add(2))));
  }
}
