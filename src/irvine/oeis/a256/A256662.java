package irvine.oeis.a256;

import irvine.oeis.a000.A000045;
import irvine.oeis.transform.GreedyRepresentation;

/**
 * A256662 Sum of absolute values of terms in the minimal alternating Fibonacci representation of n.
 * @author Gregory Morse
 */
public class A256662 extends GreedyRepresentation {

  /** Construct the sequence. */
  public A256662() {
    super(0, new A000045(), true, Statistic.ABS_SUM);
  }
}
