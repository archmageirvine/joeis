package irvine.oeis.a340;

import irvine.oeis.a000.A000203;
import irvine.oeis.a002.A002865;
import irvine.oeis.triangle.OuterProductTriangle;

/**
 * A340583 Triangle read by rows: T(n,k) = A002865(n-k)*A000203(k), 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A340583 extends OuterProductTriangle {

  /** Construct the sequence. */
  public A340583() {
    super(1, new A002865(), new A000203());
  }
}
