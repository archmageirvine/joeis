package irvine.oeis.a323;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A323090 Number of strict factorizations of n using elements of A007916 (numbers that are not perfect powers).
 * @author Gregory Morse
 */
public class A323090 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A323090() {
    super(k -> !Predicates.POWER.is(k), true);
  }
}
