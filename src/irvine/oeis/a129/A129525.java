package irvine.oeis.a129;

import java.util.stream.IntStream;

import irvine.math.predicate.Predicates;
import irvine.oeis.FiniteSequence;

/**
 * A129525 Numbers k such that all the digits of k^3 are distinct.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A129525 extends FiniteSequence {

  /** Construct the sequence. */
  public A129525() {
    super(1, FINITE, IntStream.rangeClosed(1, 2154).filter(n -> Predicates.DISTINCT_DIGITS.is(10, (long) n * n * n)).toArray());
  }
}
