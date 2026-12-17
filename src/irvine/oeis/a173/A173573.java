package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.oeis.base.DigitWeightFixedPoints;

/**
 * A173573 3-Factorions: equal to the sum of the triple factorials of their digits in base 10.
 * @author Georg Fischer, Gregory Morse
 */
public class A173573 extends DigitWeightFixedPoints {

  /** Construct the sequence. */
  public A173573() {
    super(10, d -> Functions.MULTIFACTORIAL.l(3, d));
  }
}
