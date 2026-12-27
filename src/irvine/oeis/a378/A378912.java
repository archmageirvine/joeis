package irvine.oeis.a378;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A378912 Irregular triangle read by rows: row n lists all positive m such that sigma(m) divides n, where sigma is the sum-of-divisors function (A000203).
 * @author Gregory Morse
 */
public class A378912 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A378912() {
    super(1, 1, n -> sigmaPreimages(n, true));
  }
}
