package irvine.oeis.a319;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A319408 a(n) = A319407(n)/2.
 * @author Gregory Morse
 */
public class A319408 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A319408() {
    super(1, new A319407(), k -> k.divide2());
  }
}
