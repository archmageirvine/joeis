package irvine.oeis.a121;

import irvine.math.predicate.Predicates;
import irvine.oeis.a105.A105184;

/**
 * A121608 Primes that can be written as concatenation of two composite numbers in decimal representation.
 * @author Gregory Morse
 */
public class A121608 extends A105184 {

  /** Construct the sequence. */
  public A121608() {
    super((x, y) -> !x.isOne() && !y.isOne() && !Predicates.PRIME.is(x) && !Predicates.PRIME.is(y), false, false);
  }
}
