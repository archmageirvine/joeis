package irvine.oeis.a389;

import irvine.factor.util.EulerianDivisorSums;
import irvine.oeis.FilterSequence;
import irvine.oeis.a228.A228058;

/**
 * A389219 Terms k of A228058 for which A048146(k)+A162296(k) &gt;= 2*k, where A048146 is the sum of non-unitary divisors, and A162296 is the sum of divisors that have a square factor.
 * @author Gregory Morse
 */
public class A389219 extends FilterSequence {

  /** Construct the sequence. */
  public A389219() {
    super(1, new A228058(), n -> EulerianDivisorSums.averageComplement(n).signum() <= 0);
  }
}
