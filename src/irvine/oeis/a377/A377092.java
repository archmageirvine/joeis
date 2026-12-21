package irvine.oeis.a377;

import irvine.math.predicate.Predicates;
import irvine.oeis.AbsoluteGreedySequence;

/**
 * A377092 a(0) = 0, and for any n &gt; 0, a(n) is the least integer (in absolute value) not yet in the sequence such that the absolute difference of a(n-1) and a(n) is a Fibonacci number (A000045); in case of a tie, preference is given to the positive value.
 * @author Gregory Morse
 */
public class A377092 extends AbsoluteGreedySequence {

  /** Construct the sequence. */
  public A377092() {
    super(0, (u, v) -> Predicates.FIBONACCI.is(u.subtract(v).abs()), 0);
  }
}
