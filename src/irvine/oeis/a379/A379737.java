package irvine.oeis.a379;

import irvine.oeis.triangle.FactorSumTriangle;

/**
 * A379737 Triangle read by rows where, for n &gt;= k, T(n,k) is the number of factorizations of n into distinct factors &gt; 1 with sum k.
 * @author Gregory Morse
 */
public class A379737 extends FactorSumTriangle {

  /** Construct the sequence. */
  public A379737() {
    super(false, true);
  }
}
