package irvine.oeis.a255;

import irvine.oeis.a000.A000217;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A255974 R(k), the minimal alternating triangular-number representation of k, concatenated for k = 0, 1, 2,....
 * @author Gregory Morse
 */
public class A255974 extends GreedyRepresentation {

  /** Construct the sequence. */
  public A255974() {
    super(0, new A000217(), true, Statistic.TERMS);
  }
}
