package irvine.oeis.a256;

import irvine.oeis.a000.A000290;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A256797 Nonpositive part of the minimal alternating squares representation of n.
 * @author Gregory Morse
 */
public class A256797 extends GreedyRepresentation {

  /** Construct the sequence. */
  public A256797() {
    super(1, new A000290(), true, Statistic.NEGATIVE);
  }
}
