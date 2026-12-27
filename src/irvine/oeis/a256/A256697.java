package irvine.oeis.a256;

import irvine.oeis.a000.A000217;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A256697 Trace of the minimal alternating triangular-number representation of n.
 * @author Gregory Morse
 */
public class A256697 extends GreedyRepresentation {

  /** Construct the sequence. */
  public A256697() {
    super(0, new A000217(), true, Statistic.TRACE);
  }
}
