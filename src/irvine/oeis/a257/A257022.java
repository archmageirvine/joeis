package irvine.oeis.a257;

import irvine.oeis.a002.A002620;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A257022 Trace of n in the quarter-sum representation of n.
 * @author Gregory Morse
 */
public class A257022 extends GreedyRepresentation {

  /** Construct the sequence. */
  public A257022() {
    super(0, new A002620(), false, Statistic.TRACE);
  }
}
