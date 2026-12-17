package irvine.oeis.a139;

import irvine.math.function.Functions;
import irvine.oeis.DigitSumFixedPoints;

/**
 * A139409 Numbers n such that n=d_1!!^2+d_2!!^2+...+d_k!!^2 where d_1d_2...d_k is the decimal expansion of n.
 * @author Georg Fischer
 */
public class A139409 extends DigitSumFixedPoints {

  /** Construct the sequence. */
  public A139409() {
    super(1, 1, d -> Functions.MULTIFACTORIAL.z(d).square().intValueExact(), false);
  }
}
