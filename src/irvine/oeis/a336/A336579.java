package irvine.oeis.a336;

import irvine.math.predicate.Predicates;

/**
 * A336579 Sum of prime parts, counted without multiplicity, in all compositions of n.
 * @author Gregory Morse
 */
public class A336579 extends A336875 {

  @Override
  protected long weight(final int k) {
    return Predicates.PRIME.is(k) ? k : 0;
  }
}
