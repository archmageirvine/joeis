package irvine.oeis.a097;

import irvine.math.function.Functions;
import irvine.oeis.DigitSumFixedPoints;

/**
 * A097643 Numbers n such that n=(d_1!!+d_2!!+...+d_k!!)-(d_1+d_2+...+d_k) where d_1 d_2 ... d_k is the decimal expansion of n.
 * @author Georg Fischer
 */
public class A097643 extends DigitSumFixedPoints {

  /** Construct the sequence. */
  public A097643() {
    super(1, 1, d -> Functions.MULTIFACTORIAL.i(d) - d, false);
  }
}
