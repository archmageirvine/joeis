package irvine.oeis.a268;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a014.A014574;

/**
 * A268697 Squarefree numbers n such that n^2 + 1 and n^2 - 1 are semiprime.
 * @author Gregory Morse
 */
public class A268697 extends FilterSequence {

  /** Construct the sequence. */
  public A268697() {
    super(1, new A014574(), k -> Predicates.SQUARE_FREE.is(k) && Predicates.SEMIPRIME.is(k.square().add(1)));
  }
}
