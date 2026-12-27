package irvine.oeis.a256;

import irvine.oeis.a000.A000079;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A256696 R(k), the minimal alternating binary representation of k, concatenated for k = 0, 1, 2,....
 * @author Gregory Morse
 */
public class A256696 extends GreedyRepresentation {

  /** Construct the sequence. */
  public A256696() {
    super(0, new A000079(), true, Statistic.TERMS);
  }
}
