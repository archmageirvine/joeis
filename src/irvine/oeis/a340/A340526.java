package irvine.oeis.a340;

import irvine.oeis.a000.A000041;
import irvine.oeis.a006.A006218;
import irvine.oeis.triangle.OuterProductTriangle;

/**
 * A340526 Triangle read by rows: T(n,k) = A006218(n-k+1)*A000041(k-1), 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A340526 extends OuterProductTriangle {

  /** Construct the sequence. */
  public A340526() {
    super(1, new A006218().skip(1), new A000041());
  }
}
