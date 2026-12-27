package irvine.oeis.a215;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A215941 Decimal expansion of Sum_{n &gt;= 1} 1 / L(n)^n where L(n) is the n-th Lucas number.
 * @author Gregory Morse
 */
public class A215941 extends RapidRationalSum {

  /** Construct the sequence. */
  public A215941() {
    super(1, 1, 3, k -> new Q(1, Functions.LUCAS.z(k).pow(k)));
  }
}
