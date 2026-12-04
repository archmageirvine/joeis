package irvine.oeis.a400;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;

/**
 * A400095 The sum of a pair of twin primes and also the area - perimeter of a primitive Pythagorean triple.
 * @author Sean A. Irvine
 */
public class A400095 extends FilterSequence {

  /** Construct the sequence. */
  public A400095() {
    super(1, new A400094(), k -> Predicates.PRIME.is(k.divide2().subtract(1)) && Predicates.PRIME.is(k.divide2().add(1)));
  }
}
