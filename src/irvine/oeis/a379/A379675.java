package irvine.oeis.a379;

import irvine.math.predicate.Predicates;
import irvine.oeis.AbsoluteGreedySequence;

/**
 * A379675 a(0) = 0, and for any n &gt; 0, a(n) is the least integer (in absolute value) not yet in the sequence such that the absolute difference of a(n-1) and a(n) is a square and a(n) is positive iff n is odd.
 * @author Gregory Morse
 */
public class A379675 extends AbsoluteGreedySequence {

  /** Construct the sequence. */
  public A379675() {
    super(0, (u, v) -> (u.signum() <= 0) == (v.signum() > 0) && Predicates.SQUARE.is(u.subtract(v).abs()),
            0);
  }
}
