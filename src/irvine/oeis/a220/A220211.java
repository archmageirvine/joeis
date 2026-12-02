package irvine.oeis.a220;

import irvine.oeis.a000.A000961;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A220211 The order of the one-dimensional affine group in the finite fields F_q with q &gt;= 3.
 * @author Gregory Morse
 */
public class A220211 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A220211() {
    super(1, new A000961().skip(2), v -> v.multiply(v.subtract(1)));
  }
}
