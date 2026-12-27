package irvine.oeis.a385;

import irvine.oeis.a001.A001047;
import irvine.oeis.triangle.DifferenceTriangle;
import irvine.oeis.triangle.ReversedRowTriangle;

/**
 * A385178 Triangle T(n,k) read by rows in which the n-th diagonal lists the n-th differences of A001047, 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A385178 extends ReversedRowTriangle {

  /** Construct the sequence. */
  public A385178() {
    super(new DifferenceTriangle(0, new A001047()));
  }
}
