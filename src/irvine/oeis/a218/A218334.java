package irvine.oeis.a218;

import irvine.oeis.a001.A001187;
import irvine.oeis.triangle.LabeledComponentTriangle;

/**
 * A218334 Triangular array read by rows. T(n,k) is the number of simple labeled graphs on n nodes with no isolated nodes and exactly k components. n &gt;= 2, 1 &lt;= k &lt;= floor(n/2).
 * @author Gregory Morse
 */
public class A218334 extends LabeledComponentTriangle {

  /** Construct the sequence. */
  public A218334() {
    super(2, 2, new A001187().skip(2));
  }
}
