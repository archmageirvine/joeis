package irvine.oeis.a104;

import irvine.oeis.FixedSubsetSums;
import irvine.oeis.a000.A000332;

/**
 * A104400 Sums of 10 distinct positive pentatope numbers (A000332).
 * @author Gregory Morse
 */
public class A104400 extends FixedSubsetSums {

  /** Construct the sequence. */
  public A104400() {
    super(1, new A000332().skip(4), 10);
  }
}
