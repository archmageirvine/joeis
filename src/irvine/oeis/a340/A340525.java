package irvine.oeis.a340;

import irvine.oeis.a002.A002865;
import irvine.oeis.a006.A006218;
import irvine.oeis.triangle.OuterProductTriangle;

/**
 * A340525 Triangle read by rows: T(n,k) = A006218(n-k+1)*A002865(k-1), 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A340525 extends OuterProductTriangle {

  /** Construct the sequence. */
  public A340525() {
    super(1, new A006218().skip(1), new A002865());
  }
}
