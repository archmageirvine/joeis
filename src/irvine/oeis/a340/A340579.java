package irvine.oeis.a340;

import irvine.oeis.a000.A000070;
import irvine.oeis.a000.A000203;
import irvine.oeis.triangle.OuterProductTriangle;

/**
 * A340579 Triangle read by rows: T(n,k) = A000203(n-k+1)*A000070(k-1), 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A340579 extends OuterProductTriangle {

  /** Construct the sequence. */
  public A340579() {
    super(1, new A000203(), new A000070());
  }
}
