package irvine.oeis.a353;

import irvine.oeis.transform.InverseMobiusTransformSequence;

/**
 * A353382 Inverse M\u00f6bius transform of A353380.
 * @author Gregory Morse
 */
public class A353382 extends InverseMobiusTransformSequence {

  /** Construct the sequence. */
  public A353382() {
    super(0, new A353380(), 0);
    super.next();
    setOffset(1);
  }
}
