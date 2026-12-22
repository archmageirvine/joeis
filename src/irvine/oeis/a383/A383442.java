package irvine.oeis.a383;

import irvine.math.predicate.Predicates;
import irvine.oeis.AbsoluteGreedySequence;

/**
 * A383442 a(0) = 0; thereafter a(n) is the least integer (in absolute value) not yet in the sequence such that the absolute difference between a(n-1) and a(n) is a triangular number; in case of a tie, preference is given to the positive value.
 * @author Gregory Morse
 */
public class A383442 extends AbsoluteGreedySequence {

  /** Construct the sequence. */
  public A383442() {
    super(0, (u, v) -> Predicates.TRIANGULAR.is(u.subtract(v).abs()), 0);
  }
}
