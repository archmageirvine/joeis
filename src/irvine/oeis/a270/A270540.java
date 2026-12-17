package irvine.oeis.a270;

import irvine.math.LongUtils;
import irvine.oeis.base.DigitWeightFixedPoints;

/**
 * A270540 Numbers that are equal to the number of their digits multiplied by the sum of the fifth powers of the digits.
 * @author Georg Fischer, Gregory Morse
 */
public class A270540 extends DigitWeightFixedPoints {

  /** Construct the sequence. */
  public A270540() {
    super(10, d -> LongUtils.pow(d, 5), Scale.LENGTH);
  }
}
