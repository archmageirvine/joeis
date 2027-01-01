package irvine.oeis.a385;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A385332 Integers k such that the set {k, k^2, ..., k^9} contains at least 8 zeroless numbers.
 * @author Gregory Morse
 */
public class A385332 extends FilterSequence {

  /** Construct the sequence. */
  public A385332() {
    super(1, new A000027(), k -> java.util.stream.IntStream.rangeClosed(1, 9).filter(j -> Predicates.DIGIT_CONTAINS_ZERO.is(k.pow(j))).count() <= 1);
  }
}
