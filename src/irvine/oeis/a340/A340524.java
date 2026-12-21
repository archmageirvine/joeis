package irvine.oeis.a340;

import irvine.oeis.a000.A000005;
import irvine.oeis.a002.A002865;
import irvine.oeis.triangle.OuterProductTriangle;

/**
 * A340524 Triangle read by rows: T(n,k) = A000005(n-k+1)*A002865(k-1), 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A340524 extends OuterProductTriangle {

  /** Construct the sequence. */
  public A340524() {
    super(1, new A000005(), new A002865());
  }
}
