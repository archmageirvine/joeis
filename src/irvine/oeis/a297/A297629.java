package irvine.oeis.a297;

import irvine.oeis.PrependSequence;

/**
 * A297629 a(n) = A297628(n,1).
 * @author Gregory Morse
 */
public class A297629 extends PrependSequence {

  /** Construct the sequence. */
  public A297629() {
    super(0, new A297630(), 0);
  }
}
