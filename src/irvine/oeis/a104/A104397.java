package irvine.oeis.a104;

import irvine.oeis.FixedSubsetSums;
import irvine.oeis.a000.A000332;

/**
 * A104397 Sums of 7 distinct positive pentatope numbers (A000332).
 * @author Gregory Morse
 */
public class A104397 extends FixedSubsetSums {

  /** Construct the sequence. */
  public A104397() {
    super(1, new A000332().skip(4), 7);
  }
}
