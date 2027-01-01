package irvine.oeis.a359;

import irvine.math.function.Functions;
import irvine.oeis.PartialSumProductPeaks;

/**
 * A359328 Maximum coefficient of x^2*(x^2 + x^3)*(x^2 + x^3 + x^5)*...*(x^2 + x^3 + x^5 + ... + x^prime(n)).
 * @author Gregory Morse
 */
public class A359328 extends PartialSumProductPeaks {

  /** Construct the sequence. */
  public A359328() {
    super(0, 0, Functions.PRIME::i, k -> 1);
  }
}
