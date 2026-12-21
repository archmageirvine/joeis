package irvine.oeis.a318;

import irvine.oeis.triangle.FactorSumTriangle;

/**
 * A318950 Regular triangle where T(n,k) is the number of factorizations of n into factors &gt; 1 with sum k.
 * @author Gregory Morse
 */
public class A318950 extends FactorSumTriangle {

  /** Construct the sequence. */
  public A318950() {
    super(false, false);
  }
}
