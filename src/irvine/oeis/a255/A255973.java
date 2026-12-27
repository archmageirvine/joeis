package irvine.oeis.a255;

import irvine.oeis.a000.A000045;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A255973 Trace of the minimal alternating Fibonacci representation of n.
 * @author Gregory Morse
 */
public class A255973 extends GreedyRepresentation {

  /** Construct the sequence. */
  public A255973() {
    super(0, new A000045(), true, Statistic.TRACE);
  }
}
