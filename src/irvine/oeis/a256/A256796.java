package irvine.oeis.a256;

import irvine.oeis.a000.A000290;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A256796 Positive part of the minimal alternating squares representation of n.
 * @author Gregory Morse
 */
public class A256796 extends GreedyRepresentation {

  /** Construct the sequence. */
  public A256796() {
    super(1, new A000290(), true, Statistic.POSITIVE);
  }
}
