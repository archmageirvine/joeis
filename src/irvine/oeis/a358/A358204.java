package irvine.oeis.a358;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A358204 Decimal expansion of Sum_{n &gt;= 1} (-1)^(n+1)/(2*n)^n.
 * @author Gregory Morse
 */
public class A358204 extends RapidRationalSum {

  /** Construct the sequence. */
  public A358204() {
    super(0, 1, 1, k -> new Q((k & 1) == 1 ? 1 : -1, Z.valueOf(2L * k).pow(k)));
  }
}
