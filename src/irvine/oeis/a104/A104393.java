package irvine.oeis.a104;

import irvine.oeis.FixedSubsetSums;
import irvine.oeis.a000.A000332;

/**
 * A104393 Sums of 3 distinct positive pentatope numbers (A000332).
 * @author Gregory Morse
 */
public class A104393 extends FixedSubsetSums {

  /** Construct the sequence. */
  public A104393() {
    super(0, new A000332().skip(4), 3);
  }
}
