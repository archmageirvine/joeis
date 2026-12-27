package irvine.oeis.a332;

import irvine.oeis.a331.A331781;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A332365 Triangle read by rows: T(m,n) = number of threshold functions (the function u_{0,2}(m,n) of Alekseyev et al. 2015) for m &gt;= n &gt;= 2.
 * @author Gregory Morse
 */
public class A332365 extends LambdaTriangle {

  private A332365(final A331781 coprime) {
    super(2, 2, 2, (m, n) -> A332352.count(m, n).divide2().add(2).add(coprime.a(m - 1, n - 1)));
  }

  /** Construct the sequence. */
  public A332365() {
    this(new A331781());
  }
}
