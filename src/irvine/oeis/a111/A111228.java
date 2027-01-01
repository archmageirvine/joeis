package irvine.oeis.a111;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A111228 Numbers where the digits are alternatively even and odd and no digit is 0.
 * @author Gregory Morse
 */
public class A111228 extends FilterSequence {

  /** Construct the sequence. */
  public A111228() {
    super(0, new A000027(), k -> !Predicates.DIGIT_CONTAINS_ZERO.is(k) && Predicates.DIGIT_ALTERNATING_PARITY.is(k));
  }
}
