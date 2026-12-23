package irvine.oeis.a353;

import irvine.oeis.a332.A332814;
import irvine.oeis.transform.InverseMobiusTransformSequence;

/**
 * A353364 Inverse M\u00f6bius transform of A332814.
 * @author Gregory Morse
 */
public class A353364 extends InverseMobiusTransformSequence {

  /** Construct the sequence. */
  public A353364() {
    super(0, new A332814(), 0);
    super.next();
    setOffset(1);
  }
}
