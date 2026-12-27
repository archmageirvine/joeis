package irvine.oeis.a378;

import irvine.oeis.a005.A005101;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A378736 Greatest divisor d of the n-th abundant number such that sigma(d) &lt;= 2*d &lt; A003961(d).
 * @author Gregory Morse
 */
public class A378736 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A378736() {
    super(1, new A005101(), new A378664()::a);
  }
}
