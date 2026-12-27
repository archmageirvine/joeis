package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A307036 Decimal expansion of Sum_{k &gt;= 1} sigma_3(k)/k!, where sigma_3(k) is the sum of cubes of the divisors of k (A001158).
 * @author Gregory Morse
 */
public class A307036 extends RapidRationalSum {

  /** Construct the sequence. */
  public A307036() {
    super(2, 1, 5, k -> new Q(Functions.SIGMA.z(3, k), Functions.FACTORIAL.z(k)));
  }
}
