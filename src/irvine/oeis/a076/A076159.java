package irvine.oeis.a076;

import irvine.oeis.base.DigitWeightFixedPoints;

/**
 * A076159 Numbers k such that k = sod_4 - sod_3 + sod_2 - sod_1, where sod_j is the sum of j-th powers of digits of k.
 * @author Georg Fischer, Gregory Morse
 */
public class A076159 extends DigitWeightFixedPoints {

  /** Construct the sequence. */
  public A076159() {
    super(10, d -> d * (d - 1) * (d * d + 1));
  }
}
