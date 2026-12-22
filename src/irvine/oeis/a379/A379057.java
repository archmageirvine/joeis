package irvine.oeis.a379;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.AbsoluteGreedySequence;

/**
 * A379057 a(0) = 0; thereafter a(n) is the least integer (in absolute value) not yet in the sequence such that the absolute difference between a(n-1) and a(n) is a square &gt; 1; in case of a tie, preference is given to the positive value.
 * @author Gregory Morse
 */
public class A379057 extends AbsoluteGreedySequence {

  /** Construct the sequence. */
  public A379057() {
    super(0, (u, v) -> u.subtract(v).abs().compareTo(Z.ONE) > 0 && Predicates.SQUARE.is(u
            .subtract(v).abs()), 0);
  }
}
