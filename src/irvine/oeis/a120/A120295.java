package irvine.oeis.a120;

import irvine.oeis.BinomialProductPeaks;

/**
 * A120295 Absolute value of the largest coefficient of Product[(1-x^k)^k,{k,1,n}].
 * @author Gregory Morse
 */
public class A120295 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A120295() {
    super(1, 1, k -> k, k -> -1, (k, n) -> k,
      true, false, Statistic.ABSOLUTE_MAX);
  }
}
