package irvine.oeis.a363;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000123;

/**
 * A363769 Integers k such that the number of binary partitions of 2k is not a sum of three squares.
 * @author Gregory Morse
 */
public class A363769 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A363769() {
    super(1, 0, new A000123(), (k, n) -> Predicates.SUM_OF_4_SQUARES.is(n));
  }
}
