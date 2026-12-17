package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.oeis.DigitSumFixedPoints;

/**
 * A101698 Numbers n such that n = d_1*d_1!+d_2*d_2!+...+d_k*d_k!, where d_1 d_2 ... d_k is the decimal expansion of n.
 * @author Georg Fischer
 */
public class A101698 extends DigitSumFixedPoints {

  /** Construct the sequence. */
  public A101698() {
    super(1, 0, d -> d * Functions.FACTORIAL.i(d), false);
  }
}
