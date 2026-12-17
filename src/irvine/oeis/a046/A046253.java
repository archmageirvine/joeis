package irvine.oeis.a046;

import irvine.math.LongUtils;
import irvine.oeis.base.DigitWeightFixedPoints;

/**
 * A046253 Equal to the sum of its nonzero digits raised to its own power.
 * @author Georg Fischer, Gregory Morse
 */
public class A046253 extends DigitWeightFixedPoints {

  /** Construct the sequence. */
  public A046253() {
    super(10, d -> d == 0 ? 0 : LongUtils.pow(d, d));
  }
}
