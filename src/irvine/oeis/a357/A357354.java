package irvine.oeis.a357;

import irvine.math.predicate.Predicates;

/**
 * A357354 Number of partitions of n into distinct positive squares such that the number of parts is a square.
 * @author Gregory Morse
 */
public class A357354 extends A357352 {

  /** Construct the sequence. */
  public A357354() {
    super(k -> Predicates.SQUARE.is(k));
  }
}
