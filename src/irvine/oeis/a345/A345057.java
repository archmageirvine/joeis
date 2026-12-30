package irvine.oeis.a345;

import irvine.oeis.transform.SingleTransformSequence;

/**
 * A345057 Distance to the next larger number k &gt; n for which A011772(k) = A011772(n), or 0 if no such number exists.
 * @author Gregory Morse
 */
public class A345057 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A345057() {
    super(1, (t, n) -> t.subtract(n), new A345056());
  }
}
