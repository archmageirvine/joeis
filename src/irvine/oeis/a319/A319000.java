package irvine.oeis.a319;

import irvine.oeis.triangle.FactorSumTriangle;

/**
 * A319000 Regular triangle where T(n,k) is the number of finite multisets of positive integers with product n and sum k.
 * @author Gregory Morse
 */
public class A319000 extends FactorSumTriangle {

  /** Construct the sequence. */
  public A319000() {
    super(true, false);
  }
}
