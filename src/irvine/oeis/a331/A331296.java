package irvine.oeis.a331;

import irvine.oeis.a263.A263297;
import irvine.oeis.transform.OrdinalTransformSequence;

/**
 * A331296 Number of values of k, 1 &lt;= k &lt;= n, with A263297(k) = A263297(n), where A263297(n) = max(A001222(n), A061395(n)).
 * @author Gregory Morse
 */
public class A331296 extends OrdinalTransformSequence {

  /** Construct the sequence. */
  public A331296() {
    super(1, new A263297());
  }
}
