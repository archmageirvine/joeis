package irvine.oeis.a249;

import irvine.oeis.AbelianGroupRankTriangle;
import irvine.oeis.a025.A025487;

/**
 * A249771 Irregular triangle read by rows: T(n,k) is the number of Abelian groups of order A025487(n) with k invariant factors (2 &lt;= n, 1 &lt;= k).
 * @author Gregory Morse
 */
public class A249771 extends AbelianGroupRankTriangle {

  /** Construct the sequence. */
  public A249771() {
    super(new A025487().skip(1));
  }
}
