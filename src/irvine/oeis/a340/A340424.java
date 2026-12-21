package irvine.oeis.a340;

import irvine.oeis.a002.A002865;
import irvine.oeis.a024.A024916;
import irvine.oeis.triangle.OuterProductTriangle;

/**
 * A340424 Triangle read by rows: T(n,k) = A024916(n-k+1)*A002865(k-1), 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A340424 extends OuterProductTriangle {

  /** Construct the sequence. */
  public A340424() {
    super(1, new A024916(), new A002865());
  }
}
