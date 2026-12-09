package irvine.oeis.a143;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A143693 A143691(A143691(n)).
 * @author Gregory Morse
 */
public class A143693 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A143693() {
    super(1, DirectSequence.forceCreate(1, new A143691()), new A143691());
  }
}
