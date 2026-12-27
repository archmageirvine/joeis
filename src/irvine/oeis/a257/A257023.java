package irvine.oeis.a257;

import irvine.oeis.a002.A002620;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A257023 Number of terms in the quarter-sum representation of n.
 * @author Gregory Morse
 */
public class A257023 extends GreedyRepresentation {

  /** Construct the sequence. */
  public A257023() {
    super(0, new A002620(), false, Statistic.LENGTH);
  }
}
