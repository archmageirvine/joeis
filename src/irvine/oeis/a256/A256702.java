package irvine.oeis.a256;

import irvine.oeis.a000.A000079;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A256702 Nonpositive part of the minimal alternating binary representation of n (defined at A256696).
 * @author Gregory Morse
 */
public class A256702 extends GreedyRepresentation {

  /** Construct the sequence. */
  public A256702() {
    super(1, new A000079(), true, Statistic.NEGATIVE);
  }
}
