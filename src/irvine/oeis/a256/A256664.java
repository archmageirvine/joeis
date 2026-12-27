package irvine.oeis.a256;

import irvine.oeis.a000.A000045;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A256664 Nonpositive part of the minimal alternating Fibonacci representation of n.
 * @author Gregory Morse
 */
public class A256664 extends GreedyRepresentation {

  /** Construct the sequence. */
  public A256664() {
    super(0, new A000045(), true, Statistic.NEGATIVE);
  }
}
