package irvine.oeis.a256;

import irvine.oeis.a000.A000290;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A256791 Trace of n in the minimal alternating squares representation of n.
 * @author Gregory Morse
 */
public class A256791 extends GreedyRepresentation {

  /** Construct the sequence. */
  public A256791() {
    super(0, new A000290(), true, Statistic.TRACE);
  }
}
