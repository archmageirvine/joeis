package irvine.oeis.a237;

import irvine.oeis.a184.A184387;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A237289 Sum of positive numbers k &lt;= sigma(n) that are not a sum of any subset of distinct divisors of n.
 * @author Gregory Morse
 */
public class A237289 extends PairTransformSequence {

  /** Construct the sequence. */
  public A237289() {
    super(1, new A184387(), new A237290(), (n, u, v) -> u.subtract(v));
  }
}
