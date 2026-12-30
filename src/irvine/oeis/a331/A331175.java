package irvine.oeis.a331;

import irvine.oeis.a109.A109395;
import irvine.oeis.transform.OrdinalTransformSequence;

/**
 * A331175 Number of values of k, 1 &lt;= k &lt;= n, with A109395(k) = A109395(n), where A109395(n) = n/gcd(n, phi(n)).
 * @author Gregory Morse
 */
public class A331175 extends OrdinalTransformSequence {

  /** Construct the sequence. */
  public A331175() {
    super(1, new A109395());
  }
}
