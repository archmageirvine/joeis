package irvine.oeis.a161;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A161336 Snowflake tree sequence: (A161330(n+1) - 2)/6.
 * @author Gregory Morse
 */
public class A161336 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A161336() {
    super(0, new A161330().skip(1), v -> v.subtract(2).divide(6));
  }
}
