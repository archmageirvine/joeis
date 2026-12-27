package irvine.oeis.a256;

import irvine.oeis.a000.A000079;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A256701 Positive part of the minimal alternating binary representation of n (defined at A245596).
 * @author Gregory Morse
 */
public class A256701 extends GreedyRepresentation {

  /** Construct the sequence. */
  public A256701() {
    super(1, new A000079(), true, Statistic.POSITIVE);
  }
}
