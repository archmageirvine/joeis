package irvine.oeis.a256;

import irvine.oeis.a000.A000217;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A256759 Nonpositive part of the minimal alternating triangular-number representation of n (defined at A255974).
 * @author Gregory Morse
 */
public class A256759 extends GreedyRepresentation {

  /** Construct the sequence. */
  public A256759() {
    super(1, new A000217(), true, Statistic.NEGATIVE);
  }
}
