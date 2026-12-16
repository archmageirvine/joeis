package irvine.oeis.a114;

import irvine.oeis.FixedSubsetSums;
import irvine.oeis.a000.A000578;

/**
 * A114090 Sums of 2 distinct nonnegative cubes.
 * @author Gregory Morse
 */
public class A114090 extends FixedSubsetSums {

  /** Construct the sequence. */
  public A114090() {
    super(1, new A000578(), 2);
  }
}
