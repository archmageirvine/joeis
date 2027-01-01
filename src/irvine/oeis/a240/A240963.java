package irvine.oeis.a240;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A240963 Numbers n such that the decimal expansion of n^n contains no zeros.
 * @author Gregory Morse
 */
public class A240963 extends FilterSequence {

  /** Construct the sequence. */
  public A240963() {
    super(1, new A000027(), k -> !Predicates.DIGIT_CONTAINS_ZERO.is(k.pow(k)));
  }
}
