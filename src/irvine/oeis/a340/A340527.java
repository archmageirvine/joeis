package irvine.oeis.a340;

import irvine.oeis.a000.A000041;
import irvine.oeis.a024.A024916;
import irvine.oeis.triangle.OuterProductTriangle;

/**
 * A340527 Triangle read by rows: T(n,k) = A024916(n-k+1)*A000041(k-1), 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A340527 extends OuterProductTriangle {

  /** Construct the sequence. */
  public A340527() {
    super(1, new A024916(), new A000041());
  }
}
