package irvine.oeis.a256;

import irvine.oeis.a000.A000045;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A256655 R(k), the minimal alternating Fibonacci representation of k, concatenated for k = 0, 1, 2,....
 * @author Gregory Morse
 */
public class A256655 extends GreedyRepresentation {

  /** Construct the sequence. */
  public A256655() {
    super(0, new A000045(), true, Statistic.TERMS);
  }
}
