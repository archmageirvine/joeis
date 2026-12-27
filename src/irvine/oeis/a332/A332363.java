package irvine.oeis.a332;

import irvine.oeis.a331.A331781;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A332363 Triangle read by rows: T(m,n) = number of unstable threshold functions (the function u_{0,1}(m,n) of Alekseyev et al. 2015) for m &gt;= n &gt;= 2.
 * @author Gregory Morse
 */
public class A332363 extends LambdaTriangle {

  private A332363(final A331781 coprime) {
    // Doubling both coordinates gives 4*f_1(m/2,n/2) = f_2(m,n).
    super(2, 2, 2, (m, n) -> A332352.count(m, n).divide2().add(2).subtract(coprime.a(m - 1, n - 1)));
  }

  /** Construct the sequence. */
  public A332363() {
    this(new A331781());
  }
}
