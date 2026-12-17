package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.oeis.base.DigitWeightFixedPoints;

/**
 * A140764 Numbers equal to the sum of the squares of their duodecimal digit factorials.
 * @author Georg Fischer, Gregory Morse
 */
public class A140764 extends DigitWeightFixedPoints {

  /** Construct the sequence. */
  public A140764() {
    super(12, d -> Functions.FACTORIAL.z(d).square().longValueExact());
  }
}
