package irvine.oeis.a379;

import irvine.math.predicate.Predicates;
import irvine.oeis.AbsoluteGreedySequence;

/**
 * A379854 a(0) = 0, and for any n &gt; 0, a(n) is the least integer (in absolute value) not yet in the sequence such that the absolute difference of a(n-1) and a(n) is a cube; in case of a tie, preference is given to the positive value.
 * @author Gregory Morse
 */
public class A379854 extends AbsoluteGreedySequence {

  /** Construct the sequence. */
  public A379854() {
    super(0, (u, v) -> Predicates.CUBE.is(u.subtract(v).abs()), 0);
  }
}
