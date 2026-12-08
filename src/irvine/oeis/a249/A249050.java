package irvine.oeis.a249;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A249050 a(n) = number of integers 2 &lt;= i &lt; A247665(n) that are not yet terms of A247665.
 * those terms.
 * @author Gregory Morse
 */
public class A249050 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A249050() {
    super(1, new A249049().skip(), k -> k.subtract(1));
  }
}
