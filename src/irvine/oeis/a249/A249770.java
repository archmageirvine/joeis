package irvine.oeis.a249;

import irvine.oeis.AbelianGroupRankTriangle;
import irvine.oeis.a000.A000027;

/**
 * A249770 Irregular triangle read by rows: T(n,k) is the number of Abelian groups of order n with k invariant factors (2 &lt;= n, 1 &lt;= k).
 * @author Gregory Morse
 */
public class A249770 extends AbelianGroupRankTriangle {

  /** Construct the sequence. */
  public A249770() {
    super(new A000027().skip(1));
  }
}
