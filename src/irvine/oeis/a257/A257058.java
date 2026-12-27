package irvine.oeis.a257;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a002.A002620;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A257058 Numbers k such that (# squares) &gt; (# nonsquares) in the quarter-squares representation of k.
 * @author Gregory Morse
 */
public class A257058 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A257058() {
    super(1, 0, new GreedyRepresentation(0, new A002620(), false, GreedyRepresentation.Statistic.BALANCE), t -> t.signum() > 0);
  }
}
