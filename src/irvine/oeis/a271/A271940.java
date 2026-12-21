package irvine.oeis.a271;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A271940 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having k peaks (n &gt;= 2, k &gt;= 1).
 * @author Gregory Morse
 */
public class A271940 extends BargraphTriangle {

  /** Construct the sequence. */
  public A271940() {
    super(2, 1, (s, t, h) -> t == Step.UHD ? 1 : 0);
  }
}
