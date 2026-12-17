package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.oeis.base.DigitWeightFixedPoints;

/**
 * A173577 7-Factorions: equal to the sum of the 7-fold factorials of their digits in base 10.
 * @author Georg Fischer, Gregory Morse
 */
public class A173577 extends DigitWeightFixedPoints {

  /** Construct the sequence. */
  public A173577() {
    super(10, d -> Functions.MULTIFACTORIAL.l(7, d));
  }
}
