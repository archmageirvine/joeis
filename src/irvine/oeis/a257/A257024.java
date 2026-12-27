package irvine.oeis.a257;

import irvine.oeis.a002.A002620;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A257024 Number of squares in the quarter-sum representation of n.
 * @author Gregory Morse
 */
public class A257024 extends GreedyRepresentation {

  /** Construct the sequence. */
  public A257024() {
    super(0, new A002620(), false, Statistic.SQUARES);
  }
}
