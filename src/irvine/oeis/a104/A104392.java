package irvine.oeis.a104;

import irvine.oeis.FixedSubsetSums;
import irvine.oeis.a000.A000332;

/**
 * A104392 Sums of 2 distinct positive pentatope numbers (A000332).
 * @author Gregory Morse
 */
public class A104392 extends FixedSubsetSums {

  /** Construct the sequence. */
  public A104392() {
    super(0, new A000332().skip(4), 2);
  }
}
