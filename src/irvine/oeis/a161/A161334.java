package irvine.oeis.a161;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A161334 Numbers of snowflake sequence, divided by 2: a(n) = A161330(n)/2.
 * @author Gregory Morse
 */
public class A161334 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A161334() {
    super(0, new A161330(), v -> v.divide2());
  }
}
