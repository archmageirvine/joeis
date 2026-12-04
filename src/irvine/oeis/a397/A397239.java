package irvine.oeis.a397;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a105.A105521;

/**
 * A397239 The sum of a pair of twin primes and also the area + perimeter of a primitive Pythagorean triple.
 * @author Sean A. Irvine
 */
public class A397239 extends FilterSequence {

  /** Construct the sequence. */
  public A397239() {
    super(1, new A105521(), k -> Predicates.PRIME.is(k.divide2().subtract(1)) && Predicates.PRIME.is(k.divide2().add(1)));
  }
}
