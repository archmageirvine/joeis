package irvine.oeis.a337;

import irvine.oeis.DirectSequence;
import irvine.oeis.a099.A099398;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A337995 T(n, k) = A337994(n, k) / A099398(n). Triangle read by rows, for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A337995 extends LambdaTriangle {

  private A337995(final A337994 triangle, final DirectSequence divisor) {
    super(0, (n, k) -> triangle.a(n, k).divide(divisor.a(n)));
  }

  /** Construct the sequence. */
  public A337995() {
    this(new A337994(), DirectSequence.create(new A099398()));
  }
}
