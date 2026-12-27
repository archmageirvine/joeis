package irvine.oeis.a257;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a002.A002620;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A257057 Numbers k such that (# squares) = (# nonsquares) in the quarter-squares representation of k.
 * @author Gregory Morse
 */
public class A257057 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A257057() {
    super(1, 0, new GreedyRepresentation(0, new A002620(), false, GreedyRepresentation.Statistic.BALANCE), t -> t.signum() == 0);
  }
}
