package irvine.oeis.a360;

import irvine.oeis.a001.A001187;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A360603 Triangle read by rows. T(n, k) = A360604(n, k) * A001187(k) for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A360603 extends LambdaTriangle {

  private A360603(final A360604 triangle, final A001187 graphs) {
    super(0, (n, k) -> triangle.a(n, k).multiply(graphs.a(k)));
  }

  /** Construct the sequence. */
  public A360603() {
    this(new A360604(), new A001187());
  }
}
