package irvine.oeis.a104;

import irvine.oeis.FixedSubsetSums;
import irvine.oeis.a000.A000332;

/**
 * A104398 Sums of 8 distinct positive pentatope numbers (A000332).
 * @author Gregory Morse
 */
public class A104398 extends FixedSubsetSums {

  /** Construct the sequence. */
  public A104398() {
    super(1, new A000332().skip(4), 8);
  }
}
