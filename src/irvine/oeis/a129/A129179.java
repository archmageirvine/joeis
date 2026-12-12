package irvine.oeis.a129;

import irvine.oeis.base.PathAreaTriangle;

/**
 * A129179 Triangle read by rows: T(n, k) is the number of Schroeder paths of semilength n such that the area between the x-axis and the path is k (n &gt;= 0; 0 &lt;= k &lt;= n^2).
 * @author Gregory Morse
 */
public class A129179 extends PathAreaTriangle {

  /** Construct the sequence. */
  public A129179() {
    super(2, false, Weight.AREA, n -> n * n);
  }
}
