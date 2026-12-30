package irvine.oeis.a273;

import irvine.math.predicate.Predicates;

/**
 * A273998 Number of endofunctions on [n] whose cycle lengths are primes.
 * @author Gregory Morse
 */
public class A273998 extends A273994 {

  /** Construct the sequence. */
  public A273998() {
    super(Predicates.PRIME::is);
  }
}
