package irvine.oeis.a104;

import irvine.oeis.FixedSubsetSums;
import irvine.oeis.a000.A000332;

/**
 * A104395 Sums of 5 distinct positive pentatope numbers (A000332).
 * @author Gregory Morse
 */
public class A104395 extends FixedSubsetSums {

  /** Construct the sequence. */
  public A104395() {
    super(1, new A000332().skip(4), 5);
  }
}
