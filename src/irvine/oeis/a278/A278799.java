package irvine.oeis.a278;

import irvine.math.predicate.Predicates;
import irvine.oeis.a105.A105184;

/**
 * A278799 Prime numbers that can be written as concatenation of two nonprimes in decimal representation.
 * @author Gregory Morse
 */
public class A278799 extends A105184 {

  /** Construct the sequence. */
  public A278799() {
    super((x, y) -> !Predicates.PRIME.is(x) && !Predicates.PRIME.is(y), false, false);
  }
}
